package com.Enterprise_grade.demo.controller;

import com.Enterprise_grade.demo.api.dtos.TasksDTO.CreateTaskRequest;
import com.Enterprise_grade.demo.api.dtos.TasksDTO.TaskResponse;
import com.Enterprise_grade.demo.api.dtos.TasksDTO.TaskStatusUpdateRequest;
import com.Enterprise_grade.demo.api.dtos.TasksDTO.UpdateTaskRequest;
import com.Enterprise_grade.demo.Service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    // ✅ constructor injection only
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(
            @Valid @RequestBody CreateTaskRequest request
    ) {
        return taskService.createTask(request);
    }

    @GetMapping("/{id}")
    public TaskResponse getTaskById(@PathVariable String id) {
        return taskService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public TaskResponse updateTask(
            @PathVariable String id,
            @Valid @RequestBody UpdateTaskRequest request
    ) {
        return taskService.updateTaskDetails(id, request);
    }

    @PatchMapping("/{id}/status")
    public TaskResponse updateStatus(
            @PathVariable String id,
            @Valid @RequestBody TaskStatusUpdateRequest request
    ) {
        return taskService.updateTaskStatus(id, request);
    }

    @PatchMapping("/{id}/cancel")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelTask(@PathVariable String id) {
        taskService.cancelTask(id);
    }

    @PatchMapping("/{id}/complete")
    public TaskResponse completeTask(@PathVariable String id) {
        return taskService.completeTask(id);
    }
}
