package com.adam.post.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record EditPostDTO(
        UUID id,
        @NotNull @NotBlank @Size(min = 5,max = 255) String content
) { }
