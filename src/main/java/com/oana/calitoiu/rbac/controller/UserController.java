package com.oana.calitoiu.rbac.controller;

import com.oana.calitoiu.rbac.model.UserDTO;
import com.oana.calitoiu.rbac.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller responsible for user-related operations.
 * This controller exposes endpoints for managing users
 * within the RBAC (Role-Based Access Control) system.
 * <p>
 * Responsibilities:
 * - Handle incoming HTTP requests and produce HTTP responses
 * - Delegate business logic execution to the UserService layer
 * - Act as an entry point between the API layer and the service layer
 * <p>
 * Annotations and usage:
 * - @PathVariable is used to extract parameters from the request URL
 * (e.g. user identifiers such as the user id, roleId for association, or username)
 * - @RequestBody is used to bind JSON request payloads to DTO objects
 * containing user data (e.g. username)
 * - @Valid is used to trigger automatic validation of request bodies
 * based on bean validation constraints
 */
@Tag(name = "3. Users", description = "CRUD operations for managing users (RBAC).")
@RestController
@RequestMapping("users")
public class UserController {

    private final UserService userService;

    /**
     * Constructor-based dependency injection.
     *
     * @param userService service layer handling user business logic
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * CREATE
     * <p>
     * Creates a new user and associates it with an existing role.
     * <p>
     * Controller logic:
     * - Extract roleId from the request path.
     * - Receive UserDTO from request body.
     * - Validate request body using @Valid.
     * - Delegate creation and association logic to UserService.
     * - Return the created UserDTO.
     *
     * @param roleId  role identifier used for user-role association
     * @param userDTO user data to be created, containing the unique username of the user
     * @return created user as UserDTO
     */
    @Operation(summary = "Create a user", description = "Creates a new user identified by a username and associates it with an existing role.")
    @PostMapping("role/{roleId}")
    public UserDTO createUser(@PathVariable String roleId,
                              @Valid @RequestBody UserDTO userDTO) {
        return userService.createUser(userDTO, roleId);
    }

    /**
     * READ (ALL)
     * <p>
     * Retrieves all users.
     * <p>
     * Controller logic:
     * - Handle GET request without parameters.
     * - Delegate retrieval logic to UserService.
     * - Return the list of UserDTO objects.
     *
     * @return list of all users
     */
    @Operation(summary = "Get all users", description = "Returns the list of all users.")
    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    /**
     * READ (BY ID)
     * <p>
     * Retrieves a single user by its id.
     * <p>
     * Controller logic:
     * - Extract user id from the request path.
     * - Delegate retrieval logic to UserService.
     * - Return the found UserDTO.
     *
     * @param id user identifier
     * @return user as UserDTO
     */
    @Operation(summary = "Get user by id", description = "Returns a single user by its database id.")
    @GetMapping("{id}")
    public UserDTO getUser(@PathVariable String id) {
        return userService.getUser(id);
    }

    /**
     * UPDATE
     * <p>
     * Updates an existing user by id.
     * <p>
     * Controller logic:
     * - Extract user id from the request path.
     * - Receive updated UserDTO from request body.
     * - Validate request body using @Valid.
     * - Delegate update logic to UserService.
     * - Return the updated UserDTO.
     *
     * @param id      user identifier
     * @param userDTO updated user data (contains updated username)
     * @return updated user as UserDTO
     */
    @Operation(summary = "Update user", description = "Updates an existing user by id.")
    @PutMapping("{id}")
    public UserDTO updateUser(@PathVariable String id,
                              @Valid @RequestBody UserDTO userDTO) {
        return userService.updateUser(id, userDTO);
    }

    /**
     * DELETE
     * <p>
     * Deletes a user by id.
     * <p>
     * Controller logic:
     * - Extract user id from the request path.
     * - Delegate delete logic to UserService.
     *
     * @param id user identifier
     */
    @Operation(summary = "Delete user", description = "Deletes a user by id.")
    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
    }

    /**
     * READ (BY USERNAME)
     * <p>
     * Retrieves a single user by its username.
     * <p>
     * Controller logic:
     * - Extract username from the request path.
     * - Delegate retrieval logic to UserService.
     * - Return the found UserDTO.
     *
     * @param username username used for searching the user
     * @return user as UserDTO
     */
    @Operation(summary = "Get user by username", description = "Returns a single user by its username.")
    @GetMapping("username/{username}")
    public UserDTO getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }

    /**
     * CHECK (EXISTS)
     * <p>
     * Checks whether a user with the given username exists.
     * <p>
     * Controller logic:
     * - Extract username from the request path.
     * - Delegate existence check to UserService.
     * - Return true if the user exists, otherwise false.
     *
     * @param username username to check
     * @return true if a user with the username exists, otherwise false
     */
    @Operation(summary = "Check if username exists", description = "Returns true if a user with the given username exists.")
    @GetMapping("exists/{username}")
    public boolean existsByUsername(@PathVariable String username) {
        return userService.existsByUsername(username);
    }
}
