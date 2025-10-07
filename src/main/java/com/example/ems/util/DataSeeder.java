package com.example.ems.util;

import com.example.ems.entity.Employee;
import com.example.ems.entity.Task;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds the H2 in-memory database with initial Employees and Tasks.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final TaskRepository taskRepository;

    public DataSeeder(EmployeeRepository employeeRepository, TaskRepository taskRepository) {
        this.employeeRepository = employeeRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) {
        if (employeeRepository.count() == 0) {
            // Create Employees
            Employee e1 = new Employee();
            e1.setName("Alice");
            e1.setEmail("alice@xyz.com");
            e1.setDepartment("HR");

            Employee e2 = new Employee();
            e2.setName("Bob");
            e2.setEmail("bob@xyz.com");
            e2.setDepartment("IT");

            Employee e3 = new Employee();
            e3.setName("Charlie");
            e3.setEmail("charlie@xyz.com");
            e3.setDepartment("Finance");

            employeeRepository.saveAll(List.of(e1, e2, e3));

            // Create Tasks
            List<Task> tasks = List.of(
                    createTask("Onboard new hires", "Handle HR onboarding process", Task.Status.PENDING, e1),
                    createTask("Prepare payroll", "Monthly salary processing", Task.Status.COMPLETED, e1),
                    createTask("Setup VPN access", "Grant VPN access to employees", Task.Status.IN_PROGRESS, e2),
                    createTask("Fix login bug", "Resolve authentication issue", Task.Status.PENDING, e2),
                    createTask("Upgrade server", "Update to latest OS version", Task.Status.COMPLETED, e2),
                    createTask("Prepare budget report", "Q1 financial report", Task.Status.PENDING, e3),
                    createTask("Audit invoices", "Review and validate vendor payments", Task.Status.IN_PROGRESS, e3),
                    createTask("Tax filing", "File quarterly tax returns", Task.Status.COMPLETED, e3),
                    createTask("Employee feedback", "Collect performance feedback", Task.Status.PENDING, e1),
                    createTask("System monitoring", "Set up alerts and metrics", Task.Status.IN_PROGRESS, e2)
            );

            taskRepository.saveAll(tasks);

            System.out.println("✅ Database seeded with sample employees and tasks!");
        }
    }

    private Task createTask(String title, String description, Task.Status status, Employee assignedTo) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(status);
        task.setAssignedTo(assignedTo);
        return task;
    }
}
