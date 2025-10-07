package com.example.ems.service.impl;

import com.example.ems.entity.Employee;
import com.example.ems.entity.Task;
import com.example.ems.repository.TaskDTO;
import com.example.ems.repository.TaskRepository;
import com.example.ems.service.EmployeeService;
import com.example.ems.service.TaskService;
import com.example.ems.exception.ValidationException;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository repo;
    private final EmployeeService empService;

    public TaskServiceImpl(TaskRepository repo, EmployeeService empService) {
        this.repo = repo; this.empService = empService;
    }

    @Override
    public TaskDTO assignTask(TaskDTO dto) {
        Employee e = empService.getEmployeeEntity(dto.assignedToId());
        Task t = new Task();
        t.setTitle(dto.title());
        t.setDescription(dto.description());
        t.setStatus(Task.Status.valueOf(dto.status()));
        t.setAssignedTo(e);
        repo.save(t);
        return new TaskDTO(t.getId(), t.getTitle(), t.getDescription(), t.getStatus().name(), e.getId());
    }

    @Override
    public List<TaskDTO> getTasksForEmployee(Long empId, String status) {
        List<Task> tasks = (status == null)
                ? repo.findByAssignedToId(empId)
                : repo.findByAssignedToIdAndStatus(empId, Task.Status.valueOf(status));
        return tasks.stream()
            .map(t -> new TaskDTO(t.getId(), t.getTitle(), t.getDescription(), t.getStatus().name(), empId))
            .toList();
    }

    @Override
    public TaskDTO updateTaskStatus(Long id, String status) {
        Task t = repo.findById(id).orElseThrow(() -> new ValidationException("Task not found"));
        t.setStatus(Task.Status.valueOf(status));
        repo.save(t);
        return new TaskDTO(t.getId(), t.getTitle(), t.getDescription(), t.getStatus().name(), 
                           t.getAssignedTo() != null ? t.getAssignedTo().getId() : null);
    }

    @Override
    public Map<String, Long> getCompletionStats(Long empId) {
        return repo.findByAssignedToId(empId).stream()
                .collect(Collectors.groupingBy(t -> t.getStatus().name(), Collectors.counting()));
    }
}
