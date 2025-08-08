package org.example.authcore.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.authcore.dto.AuthResponse;
import org.example.authcore.dto.LoginRequest;
import org.example.authcore.dto.RegisterRequest;
import org.example.authcore.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody @Valid RegisterRequest request
    ) {
        AuthResponse response = authService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody @Valid LoginRequest request
    ) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/auth/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String header) {
        String token = header.replace("Bearer ", "");
        authService.logout(token);
        return ResponseEntity.ok().build();
    }
}
