package com.Enterprise_grade.demo.api.dtos.UsersDTO;

import lombok.Data;

@Data
public class CreateUserRequest {
    private String username;
    private String email;
    private String password;
}
