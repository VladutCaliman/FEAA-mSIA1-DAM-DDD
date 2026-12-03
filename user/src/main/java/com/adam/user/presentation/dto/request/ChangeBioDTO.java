package com.adam.user.presentation.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChangeBioDTO(
        @NotNull @Size(max = 255) String bio
) { }
