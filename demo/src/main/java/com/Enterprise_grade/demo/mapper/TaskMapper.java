package com.Enterprise_grade.demo.mapper;
import com.Enterprise_grade.demo.api.dtos.TasksDTO.CreateTaskRequest;
import com.Enterprise_grade.demo.api.dtos.TasksDTO.TaskResponse;
import com.Enterprise_grade.demo.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    /* =========================
       Create Task
       DTO → Entity
       ========================= */

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "completedAt", ignore = true)
    @Mapping(target = "cancelledAt", ignore = true)
    @Mapping(target = "active", ignore = true)
    Task toEntity(CreateTaskRequest request);


    /* =========================
       Entity → Response DTO
       ========================= */

    @Mapping(source = "id", target = "id")
    @Mapping(source = "status", target = "status")
    TaskResponse toResponse(Task task);
}

