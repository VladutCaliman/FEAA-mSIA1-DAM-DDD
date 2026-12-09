package com.adam.user.presentation.dto.request.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LoginInfoDTO(
        @NotNull @NotBlank @Size(min = 5, max = 50) String username,
        @NotNull @NotBlank @Size(min = 8, max = 50) String password
) { }
