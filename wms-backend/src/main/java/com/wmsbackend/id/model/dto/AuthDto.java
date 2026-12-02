package com.wmsbackend.id.model.dto;

import java.util.Set;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthDto {

    public record RegisterRequest(
            @NotBlank
            @Email String email,
            @NotBlank
            @Size(min = 8, max = 100) String password,
            @NotBlank
            @Size(max = 150) String fullName
            ) {}

    public record LoginRequest(
            @NotBlank
            @Email String email,
            @NotBlank String password
            ) {}

    public record AuthResponse(
            String token,
            String tokenType,
            Long userId,
            String email,
            String fullName,
            Set<String> roles
            ) {}
}
