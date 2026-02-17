package com.Enterprise_grade.demo.Service;

import com.Enterprise_grade.demo.api.dtos.TasksDTO.CreateTaskRequest;
import com.Enterprise_grade.demo.api.dtos.TasksDTO.TaskResponse;
import com.Enterprise_grade.demo.api.dtos.TasksDTO.TaskStatusUpdateRequest;
import com.Enterprise_grade.demo.api.dtos.TasksDTO.UpdateTaskRequest;
import com.Enterprise_grade.demo.entity.Task;
import com.Enterprise_grade.demo.enums.Status;
import com.Enterprise_grade.demo.exception.*;
import com.Enterprise_grade.demo.mapper.TaskMapper;
import com.Enterprise_grade.demo.Repository.TaskRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    private String getCurrentUserId() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal()
                .toString();
    }


    @Transactional
    public TaskResponse createTask(CreateTaskRequest request) {

        String userId = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal()
                .toString();

        Task task = taskMapper.toEntity(request);
        task.setUserId(userId);

        task.setStatus(Status.CREATED);
        task.setActive(true);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());

        Task savedTask = taskRepository.save(task);

        // 🔥 ENTITY → DTO
        return taskMapper.toResponse(savedTask);
    }





    public TaskResponse getTaskById(String taskId) {

        String currentUserId = getCurrentUserId();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + taskId)
                );

        if (!task.getUserId().equals(currentUserId)) {
            throw new RuntimeException("Access denied");
        }

        return taskMapper.toResponse(task);
    }




    @Transactional
    public TaskResponse updateTaskDetails(String taskId, UpdateTaskRequest request) {

        String currentUserId = getCurrentUserId();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + taskId)
                );

        // 🔐 Ownership check
        if (!task.getUserId().equals(currentUserId)) {
            throw new InvalidTaskStateException("Access denied: Not your task");
        }

        if (task.getStatus() == Status.COMPLETED) {
            throw new TaskAlreadyCompletedException("Completed task cannot be updated");
        }

        if (request.getTitle() == null
                && request.getDescription() == null
                && request.getPriority() == null
                && request.getAssignedTo() == null) {

            throw new InvalidTaskUpdateException("No fields provided for update");
        }

        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }

        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }

        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }

        if (request.getAssignedTo() != null) {
            task.setAssignedTo(request.getAssignedTo());
        }

        Task updatedTask = taskRepository.save(task);

        return taskMapper.toResponse(updatedTask);
    }



    @Transactional
    public TaskResponse updateTaskStatus(String taskId, TaskStatusUpdateRequest request) {

        String currentUserId = getCurrentUserId();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + taskId)
                );

        // 🔐 Ownership check
        if (!task.getUserId().equals(currentUserId)) {
            throw new InvalidTaskStateException("Access denied: Not your task");
        }

        Status currentStatus = task.getStatus();
        Status newStatus = request.getStatus();

        if (currentStatus == Status.COMPLETED) {
            throw new TaskAlreadyCompletedException("Cannot change status of completed task");
        }

        if (!isValidTransition(currentStatus, newStatus)) {
            throw new InvalidTaskStatusTransitionException(
                    "Invalid status transition from " + currentStatus + " to " + newStatus
            );
        }

        task.setStatus(newStatus);

        if (newStatus == Status.COMPLETED) {
            task.setCompletedAt(LocalDateTime.now());
            task.setActive(false);
        }

        Task updatedTask = taskRepository.save(task);
        return taskMapper.toResponse(updatedTask);
    }



    @Transactional
    public void cancelTask(String taskId) {

        String currentUserId = getCurrentUserId();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + taskId)
                );

        // 🔐 Ownership check
        if (!task.getUserId().equals(currentUserId)) {
            throw new InvalidTaskStateException("Access denied: Not your task");
        }

        if (task.getStatus() == Status.COMPLETED) {
            throw new TaskAlreadyCompletedException("Completed task cannot be cancelled");
        }

        task.setStatus(Status.CANCELLED);
        task.setCancelledAt(LocalDateTime.now());
        task.setActive(false);

        taskRepository.save(task);
    }



    @Transactional
    public TaskResponse completeTask(String id) {

        String currentUserId = getCurrentUserId();

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + id)
                );

        // 🔐 Ownership check
        if (!task.getUserId().equals(currentUserId)) {
            throw new InvalidTaskStateException("Access denied: Not your task");
        }

        if (task.getStatus() == Status.CANCELLED) {
            throw new InvalidTaskStateException("Cancelled task cannot be completed");
        }

        if (task.getStatus() == Status.COMPLETED) {
            throw new InvalidTaskStateException("Task is already completed");
        }

        task.setStatus(Status.COMPLETED);
        task.setActive(false);
        task.setCompletedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());

        Task savedTask = taskRepository.save(task);

        return taskMapper.toResponse(savedTask);
    }



    private boolean isValidTransition(Status current, Status next) {

        if (current == Status.CREATED && next == Status.IN_PROGRESS) return true;
        if (current == Status.IN_PROGRESS && next == Status.COMPLETED) return true;
        if (next == Status.CANCELLED) return true;

        return false;
    }
}

