package com.Enterprise_grade.demo.api.dtos.AuthDTO;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
