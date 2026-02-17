package com.Enterprise_grade.demo.entity;

import com.Enterprise_grade.demo.api.dtos.TasksDTO.TaskResponse;
import com.Enterprise_grade.demo.enums.Priority;
import com.Enterprise_grade.demo.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "tasks")
public class Task{

    @Id
    private String id;

    private String userId;

    private String title;
    private String description;

    private Priority priority;
    private Status status;

    private String createdBy;
    private String assignedTo;

    private LocalDateTime createdAt;
    private LocalDateTime assignedAt;
    private LocalDateTime updatedAt;
    private LocalDateTime completedAt;
    private LocalDateTime cancelledAt;

    private boolean active;
}
