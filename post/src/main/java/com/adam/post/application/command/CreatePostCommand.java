package com.adam.post.application.command;

public record CreatePostCommand(
        String username,
        String content
) { }
