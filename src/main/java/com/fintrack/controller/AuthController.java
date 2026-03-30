package com.fintrack.controller;

import com.fintrack.service.AuthService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/setup")
    public ResponseEntity<Map<String, String>> setup(@Valid @RequestBody PasswordRequest request) {
        if (authService.isSetupComplete()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "Setup already complete"));
        }
        authService.setupMasterPassword(request.password());
        return ResponseEntity.ok(Map.of("message", "Master password configured"));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @Valid @RequestBody PasswordRequest request,
            HttpSession session) {
        if (!authService.isSetupComplete()) {
            return ResponseEntity.status(HttpStatus.PRECONDITION_FAILED)
                    .body(Map.of("error", "Setup not complete"));
        }
        if (authService.verifyPassword(request.password())) {
            session.setAttribute("authenticated", true);
            return ResponseEntity.ok(Map.of("message", "Login successful"));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Invalid password"));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok(Map.of("message", "Logged out"));
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> status(HttpSession session) {
        boolean authenticated = Boolean.TRUE.equals(session.getAttribute("authenticated"));
        boolean setupComplete = authService.isSetupComplete();
        return ResponseEntity.ok(Map.of(
            "authenticated", authenticated,
            "setupComplete", setupComplete
        ));
    }

    public record PasswordRequest(
        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must be at least 8 characters")
        String password
    ) {}
}
