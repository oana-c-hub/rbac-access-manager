package com.oana.calitoiu.rbac.controller;

import com.oana.calitoiu.rbac.model.PermissionDTO;
import com.oana.calitoiu.rbac.service.PermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller responsible for permission-related operations.
 * This controller exposes CRUD endpoints for managing permissions
 * within the RBAC (Role-Based Access Control) system.
 * <p>
 * Responsibilities:
 * - Handle incoming HTTP requests and produce HTTP responses
 * - Delegate business logic execution to the PermissionService layer
 * - Act as an entry point between the API layer and the service layer
 * <p>
 * Annotations and usage:
 * - @PathVariable is used to extract parameters from the request URL
 * (e.g. permission identifiers such as the permission id)
 * - @RequestBody is used to bind JSON request payloads to DTO objects
 * containing permission data such as code and description
 * - @Valid is used to trigger automatic validation of request bodies
 * based on bean validation constraints
 */

@Tag(name = "1. Permissions", description = "CRUD operations for managing permissions (RBAC).")
@RestController
@RequestMapping("permissions")
public class PermissionController {

    private final PermissionService permissionService;

    /**
     * Constructor-based dependency injection.
     *
     * @param permissionService service layer handling permission business logic
     */
    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    /**
     * CREATE
     * <p>
     * Creates a new permission.
     * <p>
     * Controller logic:
     * - Receive PermissionDTO from request body.
     * - Validate request body using @Valid.
     * - Delegate creation logic to PermissionService.
     * - Return the created PermissionDTO.
     *
     * @param permissionDTO permission data to be created
     * @return created permission as PermissionDTO
     */
    @Operation(summary = "Create a permission", description = "Creates a new permission identified by a unique code (e.g., USER_CREATE).")
    @PostMapping
    public PermissionDTO createPermission(@Valid @RequestBody PermissionDTO permissionDTO) {
        return permissionService.createPermission(permissionDTO);
    }

    /**
     * READ (ALL)
     * <p>
     * Retrieves all permissions.
     * <p>
     * Controller logic:
     * - Handle GET request without parameters.
     * - Delegate retrieval logic to PermissionService.
     * - Return the list of PermissionDTO objects.
     *
     * @return list of all permissions
     */
    @Operation(summary = "Get all permissions", description = "Returns the list of all permissions.")
    @GetMapping
    public List<PermissionDTO> getAllPermissions() {
        return permissionService.getAllPermissions();
    }

    /**
     * READ (BY ID)
     * <p>
     * Retrieves a single permission by its id.
     * <p>
     * Controller logic:
     * - Extract permission id from the path.
     * - Delegate retrieval logic to PermissionService.
     * - Return the found PermissionDTO.
     *
     * @param id permission identifier
     * @return permission as PermissionDTO
     */
    @Operation(summary = "Get a permission by id", description = "Returns a single permission by its database id.")
    @GetMapping("{id}")
    public PermissionDTO getPermission(@PathVariable Long id) {
        return permissionService.getPermission(id);
    }

    /**
     * UPDATE
     * <p>
     * Updates an existing permission by id.
     * <p>
     * Controller logic:
     * - Extract permission id from the path.
     * - Receive updated PermissionDTO from request body.
     * - Validate request body using @Valid.
     * - Delegate update logic to PermissionService.
     * - Return the updated PermissionDTO.
     *
     * @param id                  permission identifier
     * @param updatePermissionDTO updated permission data
     * @return updated permission as PermissionDTO
     */
    @Operation(summary = "Update a permission", description = "Updates an existing permission by id.")
    @PutMapping("{id}")
    public PermissionDTO updatePermission(@PathVariable Long id, @Valid @RequestBody PermissionDTO updatePermissionDTO) {
        return permissionService.updatePermission(id, updatePermissionDTO);
    }

    /**
     * DELETE
     * <p>
     * Deletes a permission by id.
     * <p>
     * Controller logic:
     * - Extract permission id from the path.
     * - Delegate delete logic to PermissionService.
     *
     * @param id permission identifier
     */
    @Operation(summary = "Delete a permission", description = "Deletes a permission by id.")
    @DeleteMapping("{id}")
    public void deletePermission(@PathVariable Long id) {
        permissionService.deletePermission(id);
    }
}
