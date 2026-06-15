package com.library.controller;

import com.library.dto.LoginRequest;
import com.library.dto.LoginResponse;
import com.library.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        if ("admin".equals(request.getUsername())
                && "admin123".equals(request.getPassword())) {

            String token =
                    JwtUtil.generateToken(
                            request.getUsername());

            return new LoginResponse(token);
        }

        throw new RuntimeException(
                "Invalid Username or Password");
    }
}