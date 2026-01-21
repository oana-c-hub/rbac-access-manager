package com.oana.calitoiu.rbac.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

/**
 * Global exception handler for REST controllers.
 * <p>
 * This class centralizes the handling of exceptions propagated to controllers.
 * In this project it is mainly used to:
 * - Log ResponseStatusException instances (400/404/409 etc.)
 * - Let Spring continue to build the HTTP response based on status and reason
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Logger instance used for writing log messages.
     * <p>
     * - Logger: an object responsible for writing messages to application logs
     *   (such as errors, warnings, or informational messages).
     * - static final: ensures a single, shared logger instance per class,
     *   which is efficient, thread-safe, and reused across all method calls.
     * - LoggerFactory.getLogger(GlobalExceptionHandler.class): creates a logger
     *   associated with this class, so log entries are clearly labeled with
     *   the class name from which they originate.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handles all ResponseStatusException exceptions propagated to controllers.
     * <p>
     * Handler logic:
     * 1) Log the exception (status + message + stack trace).
     * 2) Rethrow the same exception so Spring can return the correct HTTP response.
     *
     * @param e the propagated ResponseStatusException (e.g., BadRequestException, ResourceNotFoundException)
     */
    @ExceptionHandler(ResponseStatusException.class)
    public void handleResponseStatusException(ResponseStatusException e) {
        LOGGER.error("Exception propagated to controller: ", e);
        throw e;
    }
}

