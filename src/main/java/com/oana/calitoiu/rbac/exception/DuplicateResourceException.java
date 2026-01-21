package com.oana.calitoiu.rbac.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * Exception thrown when a client attempts to create or update
 * a resource in a way that violates uniqueness constraints.
 * <p>
 * This exception represents HTTP 409 (Conflict) errors and is used
 * to enforce uniqueness constraints defined by business rules.
 * <p>
 * Typical use cases:
 * - Creating a permission with an existing code
 * - Creating a role with an existing name
 * - Creating or updating a user with an existing username
 *
 * The exception automatically maps to HTTP 409 using Spring's
 * ResponseStatusException mechanism.
 */
public class DuplicateResourceException extends ResponseStatusException {

    /**
     * Creates a new DuplicateResourceException with a custom error message.
     *
     * @param reason detailed explanation of the conflict
     */
    public DuplicateResourceException(String reason) {
        super(HttpStatus.CONFLICT, reason);
    }
}
