// EmployeeDTO.java
package com.example.ems.dto;

import java.util.List;

import com.example.ems.repository.TaskDTO;

public record EmployeeDTO(Long id, String name, String email, String department, List<TaskDTO> tasks) {}
