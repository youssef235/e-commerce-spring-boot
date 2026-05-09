package com.rodex.rodex.features.auth.presentation.DTOs;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public class OtpRequest {

    @NotBlank(message = "Firebase ID Token is required")
    private String idToken;

    @Valid 
    private RegisterRequest userData;

    public OtpRequest() {}

    public String getIdToken() { return idToken; }
    public void setIdToken(String idToken) { this.idToken = idToken; }

    public RegisterRequest getUserData() { return userData; }
    public void setUserData(RegisterRequest userData) { this.userData = userData; }
}