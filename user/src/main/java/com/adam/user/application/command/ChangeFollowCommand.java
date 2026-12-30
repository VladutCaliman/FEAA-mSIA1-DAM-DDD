package com.adam.user.application.command;

public record ChangeFollowCommand(
    String username,
    String otherUsername
) { }
