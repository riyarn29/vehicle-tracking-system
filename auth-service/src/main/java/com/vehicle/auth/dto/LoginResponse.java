package com.vehicle.auth.dto;

public class LoginResponse {

    private String token;
    private String tokenType;
    private String email;
    private String role;
    private long expiresIn;

    public LoginResponse(
            String token,
            String email,
            String role,
            long expiresIn) {

        this.token = token;
        this.tokenType = "Bearer";
        this.email = email;
        this.role = role;
        this.expiresIn = expiresIn;
    }

    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public long getExpiresIn() {
        return expiresIn;
    }
}
