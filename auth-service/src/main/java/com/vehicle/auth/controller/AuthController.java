
package com.vehicle.auth.controller;

import com.vehicle.auth.dto.RegisterRequest;
import com.vehicle.auth.dto.LoginRequest;
import com.vehicle.auth.dto.LoginResponse;
import com.vehicle.auth.entity.User;
import com.vehicle.auth.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Register API
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest request) {

        User user = authService.register(request);

        Map<String, Object> response = Map.of(
                "message", "User registered successfully",
                "id", user.getId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole().name()
        );

        return ResponseEntity.ok(response);
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(
            @AuthenticationPrincipal Jwt jwt) {

        Map<String, Object> response = Map.of(
                "email", jwt.getSubject(),
                "role", jwt.getClaimAsString("role"),
                "message", "Token verified successfully"
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/admin/dashboard")
    public ResponseEntity<String> adminDashboard() {
        return ResponseEntity.ok("Welcome Admin! You have full access.");
    }

    @GetMapping("/manager/dashboard")
    public ResponseEntity<String> managerDashboard() {

        return ResponseEntity.ok(
                "Welcome Manager! You can manage trips, drivers and vehicles."
        );
    }
}
