package com.example.ems.controller;

import com.example.ems.repository.TaskDTO;
import com.example.ems.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class TaskControllerTest {

    @Mock
    private TaskService service;
    @InjectMocks
    private TaskController controller;
    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void testAssignTask() throws Exception {
        TaskDTO dto = new TaskDTO(1L, "Task1", "Test desc", "PENDING", 1L);
        when(service.assignTask(any(TaskDTO.class))).thenReturn(dto);

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"title":"Task1","description":"Test desc","status":"PENDING","assignedToId":1}
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Task1"));
    }

    @Test
    void testGetTasksForEmployee() throws Exception {
        when(service.getTasksForEmployee(1L, null)).thenReturn(List.of(
                new TaskDTO(1L, "Fix Bug", "Details", "COMPLETED", 1L)
        ));

        mockMvc.perform(get("/api/tasks/employee/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("COMPLETED"));
    }

    @Test
    void testUpdateTaskStatus() throws Exception {
        TaskDTO dto = new TaskDTO(1L, "Task1", "Test desc", "COMPLETED", 1L);
        when(service.updateTaskStatus(1L, "COMPLETED")).thenReturn(dto);

        mockMvc.perform(patch("/api/tasks/1/status?status=COMPLETED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }
}
