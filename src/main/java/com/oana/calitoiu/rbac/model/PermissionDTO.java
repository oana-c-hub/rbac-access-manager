package com.oana.calitoiu.rbac.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

/**
 * Permission Data Transfer Object (DTO):
 * - Represents a fine-grained access right
 * - Permissions are assigned to roles, not directly to users
 */
public record PermissionDTO(@JsonProperty(access = JsonProperty.Access.READ_ONLY)
                            Long id,

                            // Unique permission code used in access checks (e.g., USER_READ)
                            @NotBlank String code,

                            // Human-readable description of the permission
                            @NotBlank String description) {
}
