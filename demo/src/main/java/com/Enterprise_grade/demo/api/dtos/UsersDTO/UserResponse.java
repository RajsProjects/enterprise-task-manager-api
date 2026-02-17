package com.Enterprise_grade.demo.api.dtos.UsersDTO;

import lombok.Data;

@Data
public class UserResponse {
    private String id;
    private String username;
    private String email;
    private boolean active;
}
