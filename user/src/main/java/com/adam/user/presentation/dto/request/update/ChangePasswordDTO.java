package com.adam.user.presentation.dto.request.update;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChangePasswordDTO(
        @NotNull @NotBlank @Size(min = 8, max = 48) String field
) { }
