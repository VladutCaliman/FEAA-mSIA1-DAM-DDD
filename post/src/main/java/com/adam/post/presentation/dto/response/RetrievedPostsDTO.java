package com.adam.post.presentation.dto.response;

import com.adam.post.domain.enums.PostStatus;

import java.util.UUID;

public record RetrievedPostsDTO(
        UUID id,
        String content,
        PostStatus status
) { }
