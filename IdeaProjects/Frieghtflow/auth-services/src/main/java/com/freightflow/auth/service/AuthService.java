package com.freightflow.auth.service;

import com.freightflow.auth.dto.RegisterRequest;
import com.freightflow.auth.entity.User;
import com.freightflow.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.freightflow.auth.dto.LoginRequest;
import com.freightflow.auth.dto.LoginResponse;
import com.freightflow.auth.security.JwtService;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public String register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists";
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        userRepository.save(user);

        return "User Registered Successfully";


        }
    public LoginResponse login(LoginRequest request){
        User user= userRepository.findByEmail(
                        request.getEmail())
                .orElseThrow(()->
                        new RuntimeException("User not found"));
        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {
            throw new RuntimeException("Invalid Password");
        }
        String token= jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );
        return new LoginResponse(token);

    }
}