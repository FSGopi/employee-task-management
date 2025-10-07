package com.example.ems.service;

import com.example.ems.dto.EmployeeDTO;
import com.example.ems.entity.Employee;
import com.example.ems.exception.ValidationException;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.*;
import org.mockito.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repo;
    @InjectMocks
    private EmployeeServiceImpl service;

    @BeforeEach
    void setup() { MockitoAnnotations.openMocks(this); }

    @Test
    void testCreateEmployee_Success() {
        Employee e = new Employee();
        e.setId(1L);
        e.setName("Alice");
        e.setEmail("alice@xyz.com");
        e.setDepartment("HR");

        when(repo.findByEmail("alice@xyz.com")).thenReturn(Optional.empty());
        when(repo.save(any(Employee.class))).thenReturn(e);

        EmployeeDTO dto = new EmployeeDTO(null, "Alice", "alice@xyz.com", "HR", List.of());
        EmployeeDTO saved = service.createEmployee(dto);

        assertEquals("Alice", saved.name());
        verify(repo).save(any(Employee.class));
    }

    @Test
    void testCreateEmployee_DuplicateEmail() {
        Employee existing = new Employee();
        existing.setEmail("alice@xyz.com");
        when(repo.findByEmail("alice@xyz.com")).thenReturn(Optional.of(existing));

        EmployeeDTO dto = new EmployeeDTO(null, "Alice", "alice@xyz.com", "HR", List.of());

        assertThrows(ValidationException.class, () -> service.createEmployee(dto));
    }

    @Test
    void testGetEmployeeEntity_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ValidationException.class, () -> service.getEmployeeEntity(1L));
    }
}
