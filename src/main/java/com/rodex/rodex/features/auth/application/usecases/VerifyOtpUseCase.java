package com.rodex.rodex.features.auth.application.usecases;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import com.rodex.rodex.features.auth.domain.Role;
import com.rodex.rodex.features.auth.domain.User;
import com.rodex.rodex.features.auth.domain.UserRepository;
import com.rodex.rodex.features.auth.presentation.DTOs.AuthResponse;
import com.rodex.rodex.features.auth.presentation.DTOs.OtpRequest;
import com.rodex.rodex.shared.security.JwtService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VerifyOtpUseCase {

    private static final Logger log = LoggerFactory.getLogger(VerifyOtpUseCase.class);

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public VerifyOtpUseCase(
            UserRepository userRepository,
            JwtService jwtService,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AuthResponse execute(OtpRequest request) {

        try {

            log.info("🔥 OTP Registration STARTED");


            FirebaseToken decodedToken = FirebaseAuth.getInstance()
                    .verifyIdToken(request.getIdToken());

            log.info("✅ Firebase token verified");

            String firebaseUid = decodedToken.getUid();
            log.info("🆔 Firebase UID: {}", firebaseUid);

            String phone = (String) decodedToken.getClaims().get("phone_number");

            if (phone == null || phone.isBlank()) {
                phone = request.getUserData().getPhone();
            }

            log.info("📱 Phone resolved: {}", phone);

            if (phone == null || phone.isBlank()) {
                throw new RuntimeException("Phone is required");
            }


            log.info("🔍 Checking duplicates...");

            if (userRepository.existsByPhoneNumber(phone)) {
                throw new RuntimeException("Phone already exists");
            }

            if (userRepository.existsByEmail(request.getUserData().getEmail())) {
                throw new RuntimeException("Email already exists");
            }

            log.info("✔ No duplicates found");


            User user = new User();
            user.setFirstName(request.getUserData().getFirstName());
            user.setLastName(request.getUserData().getLastName());
            user.setEmail(request.getUserData().getEmail());
            user.setPhoneNumber(phone);
            user.setFirebaseUid(firebaseUid);

            user.setPassword(
                    passwordEncoder.encode(request.getUserData().getPassword())
            );

            user.setRole(Role.USER);

            log.info("💾 Saving user to database...");

            User savedUser = userRepository.save(user);


            log.info("📦 USER AFTER SAVE:");
            log.info("ID: {}", savedUser.getId());
            log.info("Email: {}", savedUser.getEmail());
            log.info("Phone: {}", savedUser.getPhoneNumber());
            log.info("FirebaseUID: {}", savedUser.getFirebaseUid());


            log.info("🎟️ Generating JWT + Response...");

            AuthResponse response = jwtService.generateAuthResponse(savedUser);


            log.info("📤 FINAL RESPONSE OBJECT:");
            log.info("Response: {}", response);


            ObjectMapper mapper = new ObjectMapper();
            log.info("📦 RESPONSE JSON:");
            log.info(mapper.writeValueAsString(response));

            log.info("🎉 OTP Registration COMPLETED SUCCESSFULLY");

            return response;

        } catch (Exception e) {

            log.error("❌ OTP REGISTRATION FAILED: {}", e.getMessage(), e);

            throw new RuntimeException(
                    "Firebase verification failed: " + e.getMessage()
            );
        }
    }
}