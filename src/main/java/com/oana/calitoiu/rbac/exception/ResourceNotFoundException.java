package com.oana.calitoiu.rbac.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * Exception thrown when a requested resource cannot be found.
 * <p>
 * This exception represents HTTP 404 (Not Found) errors and is used
 * when a client requests a resource that does not exist in the system.
 * <p>
 * Typical use cases:
 * - Retrieving a permission by a non-existent id
 * - Retrieving a role by a non-existent id
 * - Retrieving a user by a non-existent id or username
 *
 * The exception automatically maps to HTTP 404 using Spring's
 * ResponseStatusException mechanism.
 */
public class ResourceNotFoundException extends ResponseStatusException {

    /**
     * Creates a new ResourceNotFoundException with a custom error message.
     *
     * @param reason detailed explanation of which resource was not found
     */
    public ResourceNotFoundException(String reason) {
        super(HttpStatus.NOT_FOUND, reason);
    }
}

