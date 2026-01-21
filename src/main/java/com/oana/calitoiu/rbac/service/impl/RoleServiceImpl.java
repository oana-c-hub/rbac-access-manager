package com.oana.calitoiu.rbac.service.impl;

import com.oana.calitoiu.rbac.entity.Permission;
import com.oana.calitoiu.rbac.entity.Role;
import com.oana.calitoiu.rbac.exception.BadRequestException;
import com.oana.calitoiu.rbac.exception.DuplicateResourceException;
import com.oana.calitoiu.rbac.exception.ResourceNotFoundException;
import com.oana.calitoiu.rbac.model.RoleRequestDTO;
import com.oana.calitoiu.rbac.model.RoleResponseDTO;
import com.oana.calitoiu.rbac.repository.PermissionRepository;
import com.oana.calitoiu.rbac.repository.RoleRepository;
import com.oana.calitoiu.rbac.service.RoleService;
import com.oana.calitoiu.rbac.utils.ModelConverter;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for role-related business logic.
 * This class validates input data, applies business rules, and coordinates
 * repository calls and entity/DTO conversion for roles.
 * <p>
 * Main responsibilities:
 * - Validate input parameters
 * - Enforce role name uniqueness
 * - Handle role-permission association when creating a role
 * - Convert between entities and DTOs using ModelConverter
 */
@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    /**
     * Constructor-based dependency injection for required repositories.
     *
     * @param roleRepository       repository used for role persistence operations
     * @param permissionRepository repository used for permission persistence operations
     */
    public RoleServiceImpl(RoleRepository roleRepository,
                           PermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    /**
     * Creates a new role and associates it with an existing permission.
     * <p>
     * Method logic:
     * - Validate that the provided RoleRequestDTO is not null.
     * - Validate that the role name inside the request DTO is not null.
     * - Validate that the provided permissionId is not null.
     * - Enforce the business rule that role names must be unique.
     * - Load the referenced Permission from the database; throw an exception if not found.
     * - Convert the RoleRequestDTO into a Role entity and associate the loaded Permission.
     * - Save the new Role entity.
     * - Convert the saved Role entity into a RoleResponseDTO and return it.
     *
     * @param roleRequestDTO role data provided by the client (contains role name)
     * @param permissionId   id of the permission to associate with the role
     * @return the newly created role as RoleResponseDTO
     * @throws BadRequestException        if roleRequestDTO, role name, or permissionId is null
     * @throws DuplicateResourceException if a role with the same name already exists
     * @throws ResourceNotFoundException  if the referenced permission does not exist
     */
    @Override
    public RoleResponseDTO createRole(RoleRequestDTO roleRequestDTO, Long permissionId) {

        // 1) Validate input request DTO
        if (roleRequestDTO == null) {
            throw new BadRequestException("roleRequestDTO must not be null");
        }

        // 2) Validate role name
        if (roleRequestDTO.name() == null) {
            throw new BadRequestException("role name must not be null");
        }

        // 3) Validate permissionId
        if (permissionId == null) {
            throw new BadRequestException("permissionId must not be null");
        }

        // 4) Uniqueness check (business rule)
        if (roleRepository.existsByName(roleRequestDTO.name())) {
            throw new DuplicateResourceException("Role with name " + roleRequestDTO.name() + " already exists!");
        }

        // 5) Load referenced permission (must exist)
        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Permission " + permissionId + " not found in database!")
                );

        // 6) Convert request DTO to entity and associate permission
        Role role = ModelConverter.toRole(roleRequestDTO, permission);

        // 7) Save the new role entity
        Role saved = roleRepository.save(role);

        // 8) Convert and return as response DTO
        return ModelConverter.toRoleDto(saved);
    }

    /**
     * Retrieves all roles.
     * <p>
     * Method logic:
     * - Retrieve all Role entities from the database.
     * - Convert each Role entity into a RoleResponseDTO using ModelConverter.
     * - Return the list of RoleResponseDTO objects.
     *
     * @return list of roles as RoleResponseDTO objects
     */
    @Override
    public List<RoleResponseDTO> getAllRoles() {
        List<Role> roleList = roleRepository.findAll();
        return roleList.stream()
                .map(ModelConverter::toRoleDto)
                .toList();
    }

    /**
     * Retrieves a role by its id.
     * <p>
     * Method logic:
     * - Validate that the provided role id is not null.
     * - Retrieve the Role entity from the database using the provided id.
     * - Throw an exception if no role exists with the given id.
     * - Convert the retrieved Role entity into a RoleResponseDTO.
     * - Return the RoleResponseDTO.
     *
     * @param id role identifier
     * @return the role as RoleResponseDTO
     * @throws BadRequestException       if id is null
     * @throws ResourceNotFoundException if the role does not exist
     */
    @Override
    public RoleResponseDTO getRole(String id) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("role id must not be null");
        }

        // 2) Load existing role
        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role " + id + " not found in database!")
                );

        // 3) Convert and return role
        return ModelConverter.toRoleDto(role);
    }

    /**
     * Updates an existing role by id.
     * <p>
     * Method logic:
     * - Validate that the provided role id is not null.
     * - Validate that the provided RoleRequestDTO is not null.
     * - Validate that the role name inside the request DTO is not null.
     * - Retrieve the existing Role entity from the database using the provided id.
     * - Throw an exception if the role does not exist.
     * - If the requested name differs from the current role name, check uniqueness in the database.
     * - Throw an exception if another role already uses the requested name.
     * - Update the role entity with the new name.
     * - Save the updated role entity.
     * - Convert the saved Role entity into a RoleResponseDTO and return it.
     *
     * @param id             role identifier
     * @param roleRequestDTO updated role data provided by the client (contains updated role name)
     * @return the updated role as RoleResponseDTO
     * @throws BadRequestException        if id, roleRequestDTO, or role name is null
     * @throws DuplicateResourceException if the updated role name already exists
     * @throws ResourceNotFoundException  if the role to update does not exist
     */
    @Override
    public RoleResponseDTO updateRole(String id, RoleRequestDTO roleRequestDTO) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("role id must not be null");
        }

        // 2) Validate request DTO
        if (roleRequestDTO == null) {
            throw new BadRequestException("roleRequestDTO must not be null");
        }

        // 3) Validate role name
        if (roleRequestDTO.name() == null) {
            throw new BadRequestException("role name must not be null");
        }

        // 4) Load existing role
        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role " + id + " not found in database!")
                );

        // 5) Check uniqueness only if name is changed
        if (!role.getName().equals(roleRequestDTO.name())
                && roleRepository.existsByName(roleRequestDTO.name())) {
            throw new DuplicateResourceException(
                    "Role with name " + roleRequestDTO.name() + " already exists!"
            );
        }

        // 6) Update role
        role.setName(roleRequestDTO.name());

        // 7) Save updated role
        Role saved = roleRepository.save(role);

        // 8) Convert and return as response DTO
        return ModelConverter.toRoleDto(saved);
    }

    /**
     * Deletes a role by id.
     * <p>
     * Method logic:
     * - Validate that the provided role id is not null.
     * - Retrieve the Role entity from the database using the provided id.
     * - Throw an exception if the role does not exist.
     * - Delete the retrieved Role entity from the database.
     *
     * @param id role identifier
     * @throws BadRequestException       if id is null
     * @throws ResourceNotFoundException if the role does not exist
     */
    @Override
    public void deleteRole(String id) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("role id must not be null");
        }

        // 2) Load existing role
        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role " + id + " not found in database!")
                );

        // 3) Delete role
        roleRepository.delete(role);
    }
}
