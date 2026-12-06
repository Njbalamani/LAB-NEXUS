package com.labnexus.dto;

public class AuthDtos {
    public record LoginRequest(String email, String password) {}
    public record RegisterRequest(String email, String fullName, String password, Long organizationId) {}
    public record AuthResponse(String token, String email, String fullName) {}
}
