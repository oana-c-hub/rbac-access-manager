package com.oana.calitoiu.rbac.model;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO used for creating or updating roles.
 * <p>
 * Contains only client-provided data.
 */
public record RoleRequestDTO(

        /**
         * Name of the role.
         * <p>
         * Examples: ADMIN, USER.
         * Must not be blank.
         */
        @NotBlank String name
) {
}
