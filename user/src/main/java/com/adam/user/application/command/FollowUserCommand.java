package com.adam.user.application.command;

public record FollowUserCommand(
    String username,
    String toFollow
) { }
