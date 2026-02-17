package com.Enterprise_grade.demo.controller;

import com.Enterprise_grade.demo.api.dtos.UsersDTO.CreateUserRequest;
import com.Enterprise_grade.demo.api.dtos.UsersDTO.UserResponse;
import com.Enterprise_grade.demo.mapper.UserMapper;
import com.Enterprise_grade.demo.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @RequestBody CreateUserRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userMapper.toResponse(userService.createUser(request)));
    }
}
