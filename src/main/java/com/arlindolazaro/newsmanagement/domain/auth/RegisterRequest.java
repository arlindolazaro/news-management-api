package com.arlindolazaro.newsmanagement.domain.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank String username,
    @NotNull UserRole role,
    @NotBlank @Email String email,
    @NotBlank @Size(min = 6) String password
) {}