package com.oana.calitoiu.rbac.utils;

import com.oana.calitoiu.rbac.entity.Permission;
import com.oana.calitoiu.rbac.entity.Role;
import com.oana.calitoiu.rbac.entity.User;
import com.oana.calitoiu.rbac.model.PermissionDTO;
import com.oana.calitoiu.rbac.model.RoleRequestDTO;
import com.oana.calitoiu.rbac.model.RoleResponseDTO;
import com.oana.calitoiu.rbac.model.UserDTO;

import java.util.List;
import java.util.Optional;

/**
 * Utility class responsible for converting between entities and DTOs.
 * This class centralizes all mapping logic to ensure a clear separation
 * between persistence models (entities) and data transfer objects (DTOs).
 * <p>
 * Main responsibilities:
 * - Convert Permission entities to PermissionDTO objects and vice versa
 * - Convert Role entities to RoleResponseDTO objects
 * - Create Role entities from RoleRequestDTO objects and associated Permission
 * - Convert User entities to UserDTO objects
 * - Create User entities from UserDTO objects and associated Role
 * <p>
 * All methods are static because the class does not maintain state.
 */
public class ModelConverter {

    /**
     * Private constructor to prevent instantiation.
     * This class is intended to be used only through its static methods.
     */
    private ModelConverter() {
    }

    /**
     * Converts a Permission entity into a PermissionDTO.
     *
     * @param permission Permission entity retrieved from the database
     * @return PermissionDTO or null if the input is null
     */
    public static PermissionDTO toPermissionDto(Permission permission) {
        return Optional.ofNullable(permission)
                .map(p -> new PermissionDTO(p.getId(), p.getCode(), p.getDescription()))
                .orElse(null);
    }

    /**
     * Converts a PermissionDTO into a Permission entity.
     *
     * @param permissionDTO data transfer object
     * @return Permission entity or null if the input is null
     */
    public static Permission toPermission(PermissionDTO permissionDTO) {
        return Optional.ofNullable(permissionDTO)
                .map(pDTO -> new Permission(pDTO.code(), pDTO.description()))
                .orElse(null);
    }

    /**
     * Converts a Role entity into a RoleResponseDTO.
     *
     * @param role Role entity retrieved from the database
     * @return RoleResponseDTO or null if the input is null
     */
    public static RoleResponseDTO toRoleDto(Role role) {
        return Optional.ofNullable(role)
                .map(r -> new RoleResponseDTO(r.getId(), r.getName()))
                .orElse(null);
    }

    /**
     * Converts a RoleRequestDTO into a Role entity and associates it with a Permission.
     *
     * @param dto        RoleRequestDTO containing client-provided role data (name)
     * @param permission Permission entity to associate with the role
     * @return Role entity created from the request DTO and permission
     * @throws IllegalArgumentException if dto or permission is null
     */
    public static Role toRole(RoleRequestDTO dto, Permission permission) {

        if (permission == null) {
            throw new IllegalArgumentException("Permission must not be null");
        }

        return Optional.ofNullable(dto)
                .map(d -> {
                    Role role = new Role(d.name());
                    role.setPermissions(List.of(permission));
                    return role;
                })
                .orElseThrow(() -> new IllegalArgumentException("RoleRequestDTO must not be null"));
    }

    /**
     * Converts a User entity into a UserDTO.
     *
     * @param user User entity retrieved from the database
     * @return UserDTO or null if the input is null
     */
    public static UserDTO toUserDto(User user) {
        return Optional.ofNullable(user)
                .map(u -> new UserDTO(u.getId(), u.getUsername()))
                .orElse(null);
    }

    /**
     * Converts a UserDTO into a User entity and associates it with a Role.
     *
     * @param dto  UserDTO containing user data
     * @param role Role entity to associate with the user
     * @return User entity created from the DTO and role
     * @throws IllegalArgumentException if dto or role is null
     */
    public static User toUser(UserDTO dto, Role role) {

        if (role == null) {
            throw new IllegalArgumentException("Role must not be null");
        }

        return Optional.ofNullable(dto)
                .map(d -> new User(d.username(), role))
                .orElseThrow(() -> new IllegalArgumentException("UserDTO must not be null"));
    }
}
