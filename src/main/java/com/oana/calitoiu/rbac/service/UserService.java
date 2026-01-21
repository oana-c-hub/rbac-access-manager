package com.oana.calitoiu.rbac.service;

import com.oana.calitoiu.rbac.model.UserDTO;

import java.util.List;

/**
 * Service interface for user-related business logic.
 * Defines operations for managing application users and their assigned roles.
 */
public interface UserService {

    /**
     * Creates a new user based on the provided DTO and assigns an existing role identified by its ID.
     * Validation and role assignment logic are handled within the service layer.
     */
    UserDTO createUser(UserDTO userDTO, String roleId);

    /**
     * Retrieves all existing users and returns them as UserDTO objects.
     * Entity-to-DTO mapping is handled within the service layer.
     */
    List<UserDTO> getAllUsers();

    /**
     * Retrieves a user identified by its unique ID.
     */
    UserDTO getUser(String id);

    /**
     * Updates an existing user identified by its ID using the provided DTO.
     * Validation logic is handled within the service layer.
     */
    UserDTO updateUser(String id, UserDTO userDTO);

    /**
     * Deletes a user identified by its unique ID.
     * Business validation is handled within the service layer.
     */
    void deleteUser(String id);

    /**
     * Retrieves a user identified by its unique username.
     */
    UserDTO getUserByUsername(String username);

    /**
     * Checks whether a user with the given username already exists.
     * Useful for validating username uniqueness before creation.
     */
    boolean existsByUsername(String username);
}
