package com.adam.user.presentation.dto.request.update;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChangeEmailDTO(
        @NotNull @NotBlank @Size(min = 5, max = 50) String field
) { }
