package com.oana.calitoiu.rbac.service.impl;

import com.oana.calitoiu.rbac.entity.Role;
import com.oana.calitoiu.rbac.entity.User;
import com.oana.calitoiu.rbac.exception.BadRequestException;
import com.oana.calitoiu.rbac.exception.DuplicateResourceException;
import com.oana.calitoiu.rbac.exception.ResourceNotFoundException;
import com.oana.calitoiu.rbac.model.UserDTO;
import com.oana.calitoiu.rbac.repository.RoleRepository;
import com.oana.calitoiu.rbac.repository.UserRepository;
import com.oana.calitoiu.rbac.service.UserService;
import com.oana.calitoiu.rbac.utils.ModelConverter;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for user-related business logic.
 * This class validates input data, applies business rules, and coordinates
 * repository calls and entity/DTO conversion for users.
 * <p>
 * Main responsibilities:
 * - Validate input parameters
 * - Enforce username uniqueness
 * - Handle user-role association when creating a user
 * - Convert between entities and DTOs using ModelConverter
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    /**
     * Constructor-based dependency injection for required repositories.
     *
     * @param userRepository repository used for user persistence operations
     * @param roleRepository repository used for role persistence operations
     */
    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    /**
     * Creates a new user and associates it with an existing role.
     * <p>
     * Method logic:
     * - Validate that the provided roleId is not null or blank.
     * - Validate that the provided UserDTO is not null and username is not null or blank.
     * - Enforce the business rule that usernames must be unique.
     * - Load the referenced Role from the database; throw an exception if not found.
     * - Convert the UserDTO into a User entity and associate the loaded Role.
     * - Save the new User entity.
     * - Convert the saved User entity into a UserDTO and return it.
     *
     * @param userDTO user data to be created
     * @param roleId  id of the role to associate with the user
     * @return the newly created user as UserDTO
     * @throws BadRequestException        if roleId is blank, userDTO is null, or username is blank
     * @throws DuplicateResourceException if a user with the same username already exists
     * @throws ResourceNotFoundException  if the referenced role does not exist
     */
    @Override
    public UserDTO createUser(UserDTO userDTO, String roleId) {

        // 1) Validate roleId
        if (roleId == null || roleId.isBlank()) {
            throw new BadRequestException("roleId must not be blank");
        }

        // 2) Validate UserDTO and username
        if (userDTO == null || userDTO.username() == null || userDTO.username().isBlank()) {
            throw new BadRequestException("username must not be blank");
        }

        // 3) Check username uniqueness (business rule)
        if (userRepository.existsByUsername(userDTO.username())) {
            throw new DuplicateResourceException(
                    "User with username " + userDTO.username() + " already exists!"
            );
        }

        // 4) Load referenced role (must exist)
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role " + roleId + " not found in database!"));

        // 5) Convert DTO to entity and associate role
        User user = ModelConverter.toUser(userDTO, role);

        // 6) Save the user entity
        User saved = userRepository.save(user);

        // 7) Convert and return as DTO
        return ModelConverter.toUserDto(saved);
    }

    /**
     * Retrieves all users.
     * <p>
     * Method logic:
     * - Retrieve all User entities from the database.
     * - Convert each User entity into a UserDTO using ModelConverter.
     * - Return the list of UserDTO objects.
     *
     * @return list of users as UserDTO objects
     */
    @Override
    public List<UserDTO> getAllUsers() {
        List<User> userList = userRepository.findAll();
        return userList.stream()
                .map(ModelConverter::toUserDto)
                .toList();
    }

    /**
     * Retrieves a user by its id.
     * <p>
     * Method logic:
     * - Validate that the provided user id is not null.
     * - Retrieve the User entity from the database using the provided id.
     * - Throw an exception if no user exists with the given id.
     * - Convert the retrieved User entity into a UserDTO.
     * - Return the UserDTO.
     *
     * @param id user identifier
     * @return the user as UserDTO
     * @throws BadRequestException       if id is null
     * @throws ResourceNotFoundException if the user does not exist
     */
    @Override
    public UserDTO getUser(String id) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("user id must not be null");
        }

        // 2) Load existing user
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User " + id + " not found in database!"));

        // 3) Convert and return
        return ModelConverter.toUserDto(user);
    }

    /**
     * Updates an existing user by id.
     * <p>
     * Method logic:
     * - Validate that the provided user id is not null.
     * - Validate that the provided UserDTO is not null.
     * - Validate that the username inside the DTO is not null.
     * - Retrieve the existing User entity from the database using the provided id.
     * - Throw an exception if the user does not exist.
     * - If the requested username differs from the current username, check uniqueness in the database.
     * - Throw an exception if another user already uses the requested username.
     * - Update the user entity with the new username.
     * - Save the updated user entity.
     * - Convert the saved User entity into a UserDTO and return it.
     *
     * @param id      user identifier
     * @param userDTO updated user data
     * @return the updated user as UserDTO
     * @throws BadRequestException        if id, userDTO, or username is null
     * @throws DuplicateResourceException if the updated username already exists
     * @throws ResourceNotFoundException  if the user to update does not exist
     */

    @Override
    public UserDTO updateUser(String id, UserDTO userDTO) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("user id must not be null");
        }

        // 2) Validate DTO
        if (userDTO == null) {
            throw new BadRequestException("userDTO must not be null");
        }

        // 3) Validate username
        if (userDTO.username() == null) {
            throw new BadRequestException("username must not be null");
        }

        // 4) Load existing user
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User " + id + " not found in database!"));

        // 5) Check uniqueness only if username is changed
        if (!user.getUsername().equals(userDTO.username())
                && userRepository.existsByUsername(userDTO.username())) {
            throw new DuplicateResourceException(
                    "User with username " + userDTO.username() + " already exists!"
            );
        }

        // 6) Update user
        user.setUsername(userDTO.username());

        // 7) Save and return
        User saved = userRepository.save(user);
        return ModelConverter.toUserDto(saved);
    }

    /**
     * Deletes a user by id.
     * <p>
     * Method logic:
     * - Validate that the provided user id is not null.
     * - Retrieve the User entity from the database using the provided id.
     * - Throw an exception if the user does not exist.
     * - Delete the retrieved User entity from the database.
     *
     * @param id user identifier
     * @throws BadRequestException       if id is null
     * @throws ResourceNotFoundException if the user does not exist
     */
    @Override
    public void deleteUser(String id) {

        // 1) Validate id
        if (id == null) {
            throw new BadRequestException("user id must not be null");
        }

        // 2) Load existing user
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User " + id + " not found in database!"));

        // 3) Delete user
        userRepository.delete(user);
    }

    /**
     * Retrieves a user by its username.
     * <p>
     * Method logic:
     * - Validate that the provided username is not null.
     * - Retrieve the User entity from the database using the provided username.
     * - Throw an exception if no user exists with the given username.
     * - Convert the retrieved User entity into a UserDTO.
     * - Return the UserDTO.
     *
     * @param username username used for searching the user
     * @return the user as UserDTO
     * @throws BadRequestException       if username is null
     * @throws ResourceNotFoundException if the user does not exist
     */
    @Override
    public UserDTO getUserByUsername(String username) {

        // 1) Validate username
        if (username == null) {
            throw new BadRequestException("username must not be null");
        }

        // 2) Load user by username
        User user = userRepository.findByUsername(username);

        // 3) Throw if not found
        if (user == null) {
            throw new ResourceNotFoundException("User with username " + username + " not found in database!");
        }

        // 4) Convert and return
        return ModelConverter.toUserDto(user);
    }

    /**
     * Checks whether a user with the given username exists.
     * <p>
     * Method logic:
     * - Receive the username to be checked.
     * - Query the repository to verify if a user with the given username exists.
     * - Return true if the user exists, otherwise return false.
     *
     * @param username username to check
     * @return true if a user with the username exists, otherwise false
     */
    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}
