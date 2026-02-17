package com.Enterprise_grade.demo.api.dtos.TasksDTO;

import com.Enterprise_grade.demo.enums.Priority;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTaskRequest {

    @Size(max = 100)
    private String title;
    @Size(max = 500)
    private String description;

    private Priority priority;

    private String assignedTo;

}
