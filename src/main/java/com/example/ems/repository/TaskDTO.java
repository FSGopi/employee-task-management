// TaskDTO.java
package com.example.ems.repository;

public record TaskDTO(Long id, String title, String description, String status, Long assignedToId) {}
