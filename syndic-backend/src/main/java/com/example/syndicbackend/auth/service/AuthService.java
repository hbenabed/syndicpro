package com.example.syndicbackend.auth.service;

import com.example.syndicbackend.auth.dto.LoginRequest;
import com.example.syndicbackend.auth.dto.LoginResponse;
import com.example.syndicbackend.exception.customExeptions.InvalidCredentialsException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    public LoginResponse login(LoginRequest request) {

        System.out.println("LOGIN SERVICE CALLED");

        if (!"admin@example.com".equals(request.getEmail()) ||
                !"password123".equals(request.getPassword())) {

            System.out.println("INVALID CREDENTIALS");

            throw new InvalidCredentialsException("INVALID CREDENTIALS");
            
        }

        System.out.println("VALID CREDENTIALS");

        return new LoginResponse(
                1L,
                "admin@example.com",
                "Admin",
                "User"
        );
    }

    public void logout() {
        // Later
    }
}