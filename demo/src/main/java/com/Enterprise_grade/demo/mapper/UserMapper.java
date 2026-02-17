package com.Enterprise_grade.demo.mapper;

import com.Enterprise_grade.demo.api.dtos.UsersDTO.CreateUserRequest;
import com.Enterprise_grade.demo.api.dtos.UsersDTO.UserResponse;
import com.Enterprise_grade.demo.entity.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", constant = "true")
    @Mapping(
            target = "createdAt",
            expression = "java(java.time.LocalDateTime.now())"
    )

    Users toEntity(CreateUserRequest request);

    UserResponse toResponse(Users user);
}
