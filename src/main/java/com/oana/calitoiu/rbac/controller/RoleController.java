package com.oana.calitoiu.rbac.controller;

import com.oana.calitoiu.rbac.model.RoleRequestDTO;
import com.oana.calitoiu.rbac.model.RoleResponseDTO;
import com.oana.calitoiu.rbac.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller responsible for role-related operations.
 * This controller exposes CRUD endpoints for managing roles
 * within the RBAC (Role-Based Access Control) system.
 * <p>
 * Responsibilities:
 * - Handle incoming HTTP requests and produce HTTP responses
 * - Delegate business logic execution to the RoleService layer
 * - Act as an entry point between the API layer and the service layer
 * <p>
 * Annotations and usage:
 * - @PathVariable is used to extract parameters from the request URL
 * (e.g. role identifiers such as the role id, or permissionId for association)
 * - @RequestBody is used to bind JSON request payloads to DTO objects
 * containing role data (e.g. role name)
 * - @Valid is used to trigger automatic validation of request bodies
 * based on bean validation constraints
 */
@Tag(name = "2. Roles", description = "CRUD operations for managing roles (RBAC).")
@RestController
@RequestMapping("roles")
public class RoleController {

    private final RoleService roleService;

    /**
     * Constructor-based dependency injection.
     *
     * @param roleService service layer handling role business logic
     */
    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    /**
     * CREATE
     * <p>
     * Creates a new role and associates it with an existing permission.
     * <p>
     * Controller logic:
     * - Extract permissionId from the request path.
     * - Receive RoleRequestDTO from request body.
     * - Validate request body using @Valid.
     * - Delegate creation and association logic to RoleService.
     * - Return the created RoleResponseDTO.
     *
     * @param permissionId   permission identifier used for role-permission association
     * @param roleRequestDTO role data to be created (contains role name)
     * @return created role as RoleResponseDTO
     */
    @Operation(summary = "Create a role", description = "Creates a new role identified by a name and associates it with an existing permission.")
    @PostMapping("permission/{permissionId}")
    public RoleResponseDTO createRole(@PathVariable Long permissionId,
                                      @Valid @RequestBody RoleRequestDTO roleRequestDTO) {
        return roleService.createRole(roleRequestDTO, permissionId);
    }


    /**
     * READ (ALL)
     * <p>
     * Retrieves all roles.
     * <p>
     * Controller logic:
     * - Handle GET request without parameters.
     * - Delegate retrieval logic to RoleService.
     * - Return the list of RoleResponseDTO objects.
     *
     * @return list of all roles
     */
    @Operation(summary = "Get all roles", description = "Returns the list of all roles.")
    @GetMapping
    public List<RoleResponseDTO> getAllRoles() {
        return roleService.getAllRoles();
    }

    /**
     * READ (BY ID)
     * <p>
     * Retrieves a single role by its id.
     * <p>
     * Controller logic:
     * - Extract role id from the request path.
     * - Delegate retrieval logic to RoleService.
     * - Return the found RoleResponseDTO.
     *
     * @param id role identifier
     * @return role as RoleResponseDTO
     */
    @Operation(summary = "Get role by id", description = "Returns a single role by its database id.")
    @GetMapping("{id}")
    public RoleResponseDTO getRole(@PathVariable String id) {
        return roleService.getRole(id);
    }

    /**
     * UPDATE
     * <p>
     * Updates an existing role by id.
     * <p>
     * Controller logic:
     * - Extract role id from the request path.
     * - Receive updated RoleRequestDTO from request body.
     * - Validate request body using @Valid.
     * - Delegate update logic to RoleService.
     * - Return the updated RoleResponseDTO.
     *
     * @param id             role identifier
     * @param roleRequestDTO updated role data (contains updated role name)
     * @return updated role as RoleResponseDTO
     */
    @Operation(summary = "Update role", description = "Updates an existing role by id.")
    @PutMapping("{id}")
    public RoleResponseDTO updateRole(@PathVariable String id,
                                      @Valid @RequestBody RoleRequestDTO roleRequestDTO) {
        return roleService.updateRole(id, roleRequestDTO);
    }

    /**
     * DELETE
     * <p>
     * Deletes a role by id.
     * <p>
     * Controller logic:
     * - Extract role id from the request path.
     * - Delegate delete logic to RoleService.
     *
     * @param id role identifier
     */
    @Operation(summary = "Delete role", description = "Deletes a role by id.")
    @DeleteMapping("{id}")
    public void deleteRole(@PathVariable String id) {
        roleService.deleteRole(id);
    }
}

