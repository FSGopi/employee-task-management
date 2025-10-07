package com.example.ems.service;

import com.example.ems.entity.Employee;
import com.example.ems.entity.Task;
import com.example.ems.exception.ValidationException;
import com.example.ems.repository.TaskDTO;
import com.example.ems.repository.TaskRepository;
import com.example.ems.service.impl.TaskServiceImpl;
import org.junit.jupiter.api.*;
import org.mockito.*;
import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    @Mock
    private TaskRepository taskRepo;
    @Mock
    private EmployeeService empService;
    @InjectMocks
    private TaskServiceImpl taskService;

    private Employee employee;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        employee = new Employee();
        employee.setId(1L);
        employee.setName("Alice");
    }

    @Test
    void testAssignTask_Success() {
        when(empService.getEmployeeEntity(1L)).thenReturn(employee);
        TaskDTO dto = new TaskDTO(null, "Title", "Desc", "PENDING", 1L);

        TaskDTO result = taskService.assignTask(dto);

        assertEquals("PENDING", result.status());
        verify(taskRepo, times(1)).save(any(Task.class));
    }

    @Test
    void testAssignTask_EmployeeNotFound() {
        when(empService.getEmployeeEntity(1L)).thenThrow(new ValidationException("Employee not found"));
        TaskDTO dto = new TaskDTO(null, "Task1", "Desc", "PENDING", 1L);

        assertThrows(ValidationException.class, () -> taskService.assignTask(dto));
    }

    @Test
    void testGetCompletionStats_UsingStreams() {
        Task t1 = new Task(); t1.setStatus(Task.Status.COMPLETED);
        Task t2 = new Task(); t2.setStatus(Task.Status.PENDING);
        Task t3 = new Task(); t3.setStatus(Task.Status.COMPLETED);

        when(taskRepo.findByAssignedToId(1L)).thenReturn(List.of(t1, t2, t3));

        Map<String, Long> stats = taskService.getCompletionStats(1L);

        assertEquals(2, stats.get("COMPLETED"));
        assertEquals(1, stats.get("PENDING"));
    }

    @Test
    void testUpdateTaskStatus_Success() {
        Task t = new Task();
        t.setId(1L);
        t.setStatus(Task.Status.PENDING);
        when(taskRepo.findById(1L)).thenReturn(Optional.of(t));

        TaskDTO updated = taskService.updateTaskStatus(1L, "COMPLETED");

        assertEquals("COMPLETED", updated.status());
        verify(taskRepo).save(any(Task.class));
    }

    @Test
    void testUpdateTaskStatus_TaskNotFound() {
        when(taskRepo.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ValidationException.class, () -> taskService.updateTaskStatus(1L, "COMPLETED"));
    }
}
