package com.example.ems.controller;

import com.example.ems.repository.TaskDTO;
import com.example.ems.service.TaskService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;
    public TaskController(TaskService service) { this.service = service; }

    @PostMapping
    public TaskDTO assign(@RequestBody TaskDTO dto) { return service.assignTask(dto); }

    @GetMapping("/employee/{id}")
    public List<TaskDTO> getTasks(@PathVariable Long id, @RequestParam(required = false) String status) {
        return service.getTasksForEmployee(id, status);
    }

    @PatchMapping("/{id}/status")
    public TaskDTO updateStatus(@PathVariable Long id, @RequestParam String status) {
        return service.updateTaskStatus(id, status);
    }

    @GetMapping("/employee/{id}/stats")
    public Map<String, Long> stats(@PathVariable Long id) { return service.getCompletionStats(id); }
}
