package com.example.ems.exception;

/**
 * Thrown when a requested entity (Employee, Task, etc.) is not found in the system.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
