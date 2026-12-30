package com.adam.post.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreatePostDTO(
        @NotNull @NotBlank @Size(min = 5,max = 255) String content
) { }
