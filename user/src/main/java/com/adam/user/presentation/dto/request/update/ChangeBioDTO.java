package com.adam.user.presentation.dto.request.update;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChangeBioDTO(
        @NotNull @Size(max = 255) String field
) { }
