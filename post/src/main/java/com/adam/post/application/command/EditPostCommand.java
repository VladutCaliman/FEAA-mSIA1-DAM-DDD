package com.adam.post.application.command;

import java.util.UUID;

public record EditPostCommand(
    String username,
    UUID id,
    String content
) { }
