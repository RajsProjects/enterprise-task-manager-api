package com.Enterprise_grade.demo.Service;

import com.Enterprise_grade.demo.Repository.UserRepository;
import com.Enterprise_grade.demo.Security.JwtUtil;
import com.Enterprise_grade.demo.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public String login(String username, String password) {

        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(user.getId());
    }

    public void register(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
    }
}
