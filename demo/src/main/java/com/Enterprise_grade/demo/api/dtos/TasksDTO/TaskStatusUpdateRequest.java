package com.Enterprise_grade.demo.api.dtos.TasksDTO;

import com.Enterprise_grade.demo.enums.Status;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskStatusUpdateRequest {
    @NotNull
    private Status status;


}
