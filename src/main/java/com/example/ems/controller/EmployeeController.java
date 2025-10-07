package com.example.ems.controller;

import com.example.ems.dto.EmployeeDTO;
import com.example.ems.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service) { this.service = service; }

    @PostMapping
    public EmployeeDTO create(@RequestBody EmployeeDTO dto) { return service.createEmployee(dto); }

    @GetMapping
    public List<EmployeeDTO> all() { return service.getAllEmployees(); }
}
