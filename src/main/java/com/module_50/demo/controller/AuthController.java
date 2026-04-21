package com.module_50.demo.controller;

import com.module_50.demo.dto.UserRequest;
import com.module_50.demo.repository.UserRepository;
import com.module_50.demo.util.UserUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRequest request) {
        userRepository.save(UserUtils.toEntity(request.email(), passwordEncoder.encode(request.password())));
        return ResponseEntity.status(CREATED).body("User registered!");
    }
}
