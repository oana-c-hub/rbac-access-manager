package com.oana.calitoiu.rbac.service;

import com.oana.calitoiu.rbac.model.PermissionDTO;

import java.util.List;

/**
 * Service interface for permission-related business logic.
 * Defines operations for managing permissions.
 */
public interface PermissionService {

    /**
     * Creates a new permission based on the provided DTO.
     * Validation logic is handled within the service layer.
     */
    PermissionDTO createPermission(PermissionDTO permissionDTO);

    /**
     * Retrieves all existing permissions and returns them as PermissionDTO objects.
     * Entity-to-DTO mapping is handled within the service layer.
     */
    List<PermissionDTO> getAllPermissions();

    /**
     * Retrieves a permission identified by its unique ID, returns it as a PermissionDTO.
     */
    PermissionDTO getPermission(Long id);

    /**
     * Updates an existing permission identified by its ID using the provided DTO.
     * Validation logic is handled within the service layer.
     */
    PermissionDTO updatePermission(Long id, PermissionDTO permissionDTO);

    /**
     * Deletes a permission identified by its unique ID.
     * Business validation is handled within the service layer.
     */
    void deletePermission(Long id);
}

