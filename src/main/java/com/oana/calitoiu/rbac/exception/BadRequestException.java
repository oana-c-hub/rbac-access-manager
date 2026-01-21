package com.oana.calitoiu.rbac.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * Exception thrown when a client sends an invalid request.
 * <p>
 * This exception represents HTTP 400 (Bad Request) errors and is used
 * when input data is missing, null, invalid, or does not respect
 * business validation rules.
 * <p>
 * Typical use cases:
 * - Required path variables are null
 * - Required request body fields are null
 * - Invalid input values sent by the client
 *
 * The exception automatically maps to HTTP 400 using Spring's
 * ResponseStatusException mechanism.
 */
public class BadRequestException extends ResponseStatusException {

    /**
     * Creates a new BadRequestException with a custom error message.
     *
     * @param reason detailed explanation of why the request is invalid
     */
    public BadRequestException(String reason) {
        super(HttpStatus.BAD_REQUEST, reason);
    }
}
