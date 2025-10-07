package com.example.ems.exception;

/**
 * Thrown when a validation rule is violated — for example:
 * - Duplicate email on employee creation
 * - Invalid status input
 * - Task assigned to non-existent employee
 */
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
