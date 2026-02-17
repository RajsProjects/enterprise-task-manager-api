package com.Enterprise_grade.demo.api.dtos.TasksDTO;

import com.Enterprise_grade.demo.enums.Priority;
import com.Enterprise_grade.demo.enums.Status;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {

    private String id;
    private String title;
    private String createdBy;

    private Priority priority;
    private Status status;

    private String description;
    private String assignedTo;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime completedAt;
    private LocalDateTime cancelledAt;
}
