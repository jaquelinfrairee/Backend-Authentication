package com.example.authapi.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder // ✅ this is required to use AuthResponse.builder()


public class AuthResponse {
    private String token;

    public AuthResponse() {
    }

    public AuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
