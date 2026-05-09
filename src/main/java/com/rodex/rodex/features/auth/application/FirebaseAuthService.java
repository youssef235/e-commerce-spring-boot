package com.rodex.rodex.features.auth.application;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FirebaseAuthService {

    private static final Logger log = LoggerFactory.getLogger(FirebaseAuthService.class);

    public FirebaseToken verifyToken(String idToken) {
        try {

            log.info("🔐 Verifying Firebase token...");

            FirebaseToken token = FirebaseAuth.getInstance().verifyIdToken(idToken);

            log.info("✅ Firebase token valid for UID: {}", token.getUid());

            return token;

        } catch (Exception e) {
            log.error("❌ Firebase token invalid: {}", e.getMessage());
            throw new RuntimeException("Invalid Firebase Token");
        }
    }
}