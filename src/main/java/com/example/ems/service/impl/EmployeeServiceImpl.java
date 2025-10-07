package com.example.ems.service.impl;

import com.example.ems.dto.EmployeeDTO;
import com.example.ems.entity.Employee;
import com.example.ems.exception.ValidationException;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.service.EmployeeService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeServiceImpl(EmployeeRepository repo) { this.repo = repo; }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        if (repo.findByEmail(dto.email()).isPresent()) {
            throw new ValidationException("Email already exists");
        }
        Employee e = new Employee();
        e.setName(dto.name());
        e.setEmail(dto.email());
        e.setDepartment(dto.department());
        repo.save(e);
        return new EmployeeDTO(e.getId(), e.getName(), e.getEmail(), e.getDepartment(), List.of());
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        return repo.findAll().stream()
            .map(e -> new EmployeeDTO(e.getId(), e.getName(), e.getEmail(), e.getDepartment(), List.of()))
            .toList();
    }

    @Override
    public Employee getEmployeeEntity(Long id) {
        return repo.findById(id).orElseThrow(() -> new ValidationException("Employee not found"));
    }
}
