package com.freightflow.auth.controller;

import com.freightflow.auth.dto.RegisterRequest;
import com.freightflow.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.freightflow.auth.dto.LoginRequest;
import com.freightflow.auth.dto.LoginResponse;
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
@PostMapping("/login")
public LoginResponse login(
        @RequestBody LoginRequest request) {
    return authService.login(request);
}

    @PostMapping("/register")
    public String register (@RequestBody RegisterRequest request){
        return authService.register(request);
    }
}
