package com.example.ems.service;

import java.util.List;
import java.util.Map;

import com.example.ems.repository.TaskDTO;

public interface TaskService {
    TaskDTO assignTask(TaskDTO dto);
    List<TaskDTO> getTasksForEmployee(Long employeeId, String status);
    TaskDTO updateTaskStatus(Long taskId, String status);
    Map<String, Long> getCompletionStats(Long employeeId);
}
