package com.adam.user.application.command;

public record ChangeUsernameCommand(
        String name,
        String username
) { }
