package com.oana.campusconnect.controllers;

import com.oana.campusconnect.dto.LoginRequest;
import com.oana.campusconnect.dto.RegisterRequest;
import com.oana.campusconnect.dto.UserResponse;
import com.oana.campusconnect.exceptions.InvalidCredentialsException;
import com.oana.campusconnect.exceptions.UsernameAlreadyExistsException;

import com.oana.campusconnect.security.SecurityUser;
import com.oana.campusconnect.services.UserService;
import org.springframework.http.HttpStatus;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService users;

    public AuthController(UserService u) {
        this.users=u;
    }

    @PostMapping("/register")
    public UserResponse register(@RequestBody RegisterRequest req) throws UsernameAlreadyExistsException {
        return new UserResponse(users.register(req.username, req.email, req.password, req.studyProgram));
    }

    @PostMapping("/loginjs")
    public UserResponse loginjs(@RequestBody LoginRequest req) throws InvalidCredentialsException {
        return new UserResponse(users.login(req.username, req.password));
    }

    // NOTE: With Spring Security formLogin enabled at /auth/login, this JSON login endpoint is typically bypassed.
    // It is kept for flexibility/testing.
    @GetMapping("/me")
    public UserResponse me(@AuthenticationPrincipal SecurityUser user) {
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        return new UserResponse(user.getDomainUser());
    }

}

