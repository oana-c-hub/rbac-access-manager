package com.oana.calitoiu.rbac.service.impl;

import com.oana.calitoiu.rbac.entity.Permission;
import com.oana.calitoiu.rbac.exception.BadRequestException;
import com.oana.calitoiu.rbac.exception.DuplicateResourceException;
import com.oana.calitoiu.rbac.exception.ResourceNotFoundException;
import com.oana.calitoiu.rbac.model.PermissionDTO;
import com.oana.calitoiu.rbac.repository.PermissionRepository;
import com.oana.calitoiu.rbac.service.PermissionService;
import com.oana.calitoiu.rbac.utils.ModelConverter;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for permission-related business logic.
 * This class validates input data, applies business rules, and coordinates
 * repository calls and entity/DTO conversion for permissions.
 * <p>
 * Main responsibilities:
 * - Validate input parameters
 * - Enforce permission code uniqueness
 * - Convert between entities and DTOs using ModelConverter
 */
@Service
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;

    /**
     * Constructor-based dependency injection for the required repository.
     *
     * @param permissionRepository repository used for permission persistence operations
     */
    public PermissionServiceImpl(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    /**
     * Creates a new permission.
     * <p>
     * Method logic:
     * - Validate that the provided PermissionDTO is not null.
     * - Validate that the permission code inside the DTO is not null.
     * - Enforce the business rule that permission codes must be unique.
     * - Convert the PermissionDTO into a Permission entity.
     * - Save the new Permission entity.
     * - Convert the saved Permission entity into a PermissionDTO and return it.
     *
     * @param newPermissionDTO permission data to be created
     * @return the newly created permission as PermissionDTO
     * @throws BadRequestException        if the DTO is null or the permission code is null
     * @throws DuplicateResourceException if a permission with the same code already exists
     */
    @Override
    public PermissionDTO createPermission(PermissionDTO newPermissionDTO) {

        // 1) Validate DTO
        if (newPermissionDTO == null) {
            throw new BadRequestException("permissionDTO must not be null");
        }

        // 2) Validate code
        if (newPermissionDTO.code() == null) {
            throw new BadRequestException("permission code must not be null");
        }

        // 3) Check permission code uniqueness (business rule)
        if (permissionRepository.existsByCode(newPermissionDTO.code())) {
            throw new DuplicateResourceException(
                    "Permission with code " + newPermissionDTO.code() + " already exists!");
        }

        // 4) Convert DTO to entity
        Permission permission = ModelConverter.toPermission(newPermissionDTO);

        // 5) Save the new Permission entity
        Permission createdPermission = permissionRepository.save(permission);

        // 6) Convert and return as DTO
        return ModelConverter.toPermissionDto(createdPermission);
    }

    /**
     * Retrieves all permissions.
     * <p>
     * Method logic:
     * - Retrieve all Permission entities from the database.
     * - Convert each Permission entity into a PermissionDTO using ModelConverter.
     * - Return the list of PermissionDTO objects.
     *
     * @return list of permissions as PermissionDTO objects
     */
    @Override
    public List<PermissionDTO> getAllPermissions() {
        List<Permission> permissionList = permissionRepository.findAll();
        return permissionList.stream()
                .map(ModelConverter::toPermissionDto)
                .toList();
    }

    /**
     * Retrieves a permission by its id.
     * <p>
     * Method logic:
     * - Validate that the provided permission id is not null.
     * - Retrieve the Permission entity from the database using the provided id.
     * - Throw an exception if no permission exists with the given id.
     * - Convert the retrieved Permission entity into a PermissionDTO.
     * - Return the PermissionDTO.
     *
     * @param id permission identifier
     * @return the permission as PermissionDTO
     * @throws BadRequestException       if id is null
     * @throws ResourceNotFoundException if the permission does not exist
     */
    @Override
    public PermissionDTO getPermission(Long id) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("permission id must not be null");
        }

        // 2) Load existing permission
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Permission " + id + " not found in database!")
                );

        // 3) Convert and return
        return ModelConverter.toPermissionDto(permission);
    }

    /**
     * Updates an existing permission by id.
     * <p>
     * Method logic:
     * - Validate that the provided permission id is not null.
     * - Validate that the provided PermissionDTO is not null.
     * - Validate that the permission code inside the DTO is not null.
     * - Retrieve the existing Permission entity from the database using the provided id.
     * - Throw an exception if the permission does not exist.
     * - If the requested code differs from the current code, check uniqueness in the database.
     * - Throw an exception if another permission already uses the requested code.
     * - Update the permission entity with the new code and description.
     * - Save the updated permission entity.
     * - Convert the saved Permission entity into a PermissionDTO and return it.
     *
     * @param id                   permission identifier
     * @param updatedPermissionDTO updated permission data
     * @return the updated permission as PermissionDTO
     * @throws BadRequestException        if id, DTO, or permission code is null
     * @throws DuplicateResourceException if the updated permission code already exists
     * @throws ResourceNotFoundException  if the permission to update does not exist
     */
    @Override
    public PermissionDTO updatePermission(Long id, PermissionDTO updatedPermissionDTO) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("permission id must not be null");
        }

        // 2) Validate DTO
        if (updatedPermissionDTO == null) {
            throw new BadRequestException("permissionDTO must not be null");
        }

        // 3) Validate code
        if (updatedPermissionDTO.code() == null) {
            throw new BadRequestException("permission code must not be null");
        }

        // 4) Load existing permission
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Permission " + id + " not found in database!")
                );

        // 5) Check uniqueness only if code is changed
        if (!permission.getCode().equals(updatedPermissionDTO.code())
                && permissionRepository.existsByCode(updatedPermissionDTO.code())) {
            throw new DuplicateResourceException(
                    "Permission with code " + updatedPermissionDTO.code() + " already exists!"
            );
        }

        // 6) Update permission
        permission.setCode(updatedPermissionDTO.code());
        permission.setDescription(updatedPermissionDTO.description());

        // 7) Save and return
        Permission updatedPermission = permissionRepository.save(permission);
        return ModelConverter.toPermissionDto(updatedPermission);

    }

    /**
     * Deletes a permission by id.
     * <p>
     * Method logic:
     * - Validate that the provided permission id is not null.
     * - Retrieve the Permission entity from the database using the provided id.
     * - Throw an exception if the permission does not exist.
     * - Delete the retrieved Permission entity from the database.
     *
     * @param id permission identifier
     * @throws BadRequestException       if id is null
     * @throws ResourceNotFoundException if the permission does not exist
     */
    @Override
    public void deletePermission(Long id) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("permission id must not be null");
        }

        // 2) Load existing permission
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Permission " + id + " not found in database!")
                );

        // 3) Delete permission
        permissionRepository.delete(permission);
    }
}
