package com.upiiz.deportes.dtos;

import lombok.Data;


public class AuthModels {

    @Data
    public static class RegisterRequest {
        private String username;
        private String password;
        private String role; // "ADMIN" o "USER"
    }

    @Data
    public static class LoginRequest {
        private String username;
        private String password;
    }

    @Data
    public static class AuthResponse {
        private String token;

        public AuthResponse(String token) {
            this.token = token;
        }
    }
}