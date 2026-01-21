package com.oana.calitoiu.rbac.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

/**
 * User Data Transfer Object (DTO):
 * - Used to expose user data through the API
 * - Does not expose internal entity relationships
 * - Role assignment is handled separately in the service layer
 */
public record UserDTO(@JsonProperty(access = JsonProperty.Access.READ_ONLY)
                      String id,

                      // Username provided by the client; must not be blank
                      @NotBlank String username) {
}
