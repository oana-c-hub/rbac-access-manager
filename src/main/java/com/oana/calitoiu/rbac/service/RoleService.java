package com.oana.calitoiu.rbac.service;

import com.oana.calitoiu.rbac.model.RoleRequestDTO;
import com.oana.calitoiu.rbac.model.RoleResponseDTO;

import java.util.List;

/**
 * Service interface for role-related business logic.
 * Defines operations for managing roles and their associated permissions.
 */
public interface RoleService {

    /**
     * Creates a new role from client-provided data and associates it with an existing permission.
     *
     * @param roleRequestDTO role data provided by the client (e.g., role name)
     * @param permissionId   identifier of the permission to associate with the role
     * @return the created role as RoleResponseDTO
     */
    RoleResponseDTO createRole(RoleRequestDTO roleRequestDTO, Long permissionId);

    /**
     * Retrieves all roles.
     *
     * @return list of roles as RoleResponseDTO objects
     */
    List<RoleResponseDTO> getAllRoles();

    /**
     * Retrieves a role by its id.
     *
     * @param id role identifier
     * @return the role as RoleResponseDTO
     */
    RoleResponseDTO getRole(String id);

    /**
     * Updates an existing role by id using client-provided data.
     *
     * @param id             role identifier
     * @param roleRequestDTO updated role data provided by the client (e.g., role name)
     * @return the updated role as RoleResponseDTO
     */
    RoleResponseDTO updateRole(String id, RoleRequestDTO roleRequestDTO);

    /**
     * Deletes a role by its id.
     *
     * @param id role identifier
     */
    void deleteRole(String id);
}
