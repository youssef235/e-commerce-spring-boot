package com.rodex.rodex.features.auth.presentation;

import com.rodex.rodex.features.auth.application.usecases.LoginUseCase;
import com.rodex.rodex.features.auth.application.usecases.VerifyOtpUseCase;
import com.rodex.rodex.features.auth.presentation.DTOs.AuthResponse;
import com.rodex.rodex.features.auth.presentation.DTOs.LoginRequest;
import com.rodex.rodex.features.auth.presentation.DTOs.OtpRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final LoginUseCase loginUseCase;
    private final VerifyOtpUseCase verifyOtpUseCase;

    public AuthController(
            LoginUseCase loginUseCase,
            VerifyOtpUseCase verifyOtpUseCase
    ) {
        this.loginUseCase = loginUseCase;
        this.verifyOtpUseCase = verifyOtpUseCase;
    }

    @PostMapping("/verify-and-register")
    public ResponseEntity<AuthResponse> verifyAndRegister(
            @Valid @RequestBody OtpRequest request
    ) {

        log.info("📥 Received OTP registration request");

        AuthResponse response = verifyOtpUseCase.execute(request);

        log.info("📤 Sending response back to client");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {

        log.info("📥 Login request received");

        AuthResponse response = loginUseCase.execute(request);

        log.info("📤 Login response sent");

        return ResponseEntity.ok(response);
    }
}