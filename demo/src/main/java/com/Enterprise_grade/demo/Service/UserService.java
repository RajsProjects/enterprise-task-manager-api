package com.Enterprise_grade.demo.Service;

import com.Enterprise_grade.demo.api.dtos.UsersDTO.CreateUserRequest;
import com.Enterprise_grade.demo.entity.Users;
import com.Enterprise_grade.demo.exception.BusinessException;
import com.Enterprise_grade.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public Users createUser(CreateUserRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException(
                    "USERNAME_EXISTS",
                    "Username already taken",
                    HttpStatus.CONFLICT
            );
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(
                    "EMAIL_EXISTS",
                    "Email already registered",
                    HttpStatus.CONFLICT
            );
        }

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setActive(true);
        user.setCreatedAt(java.time.LocalDateTime.now());

        return userRepository.save(user);
    }
}
