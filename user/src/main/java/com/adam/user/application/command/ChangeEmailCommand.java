package com.adam.user.application.command;

public record ChangeEmailCommand(
        String email,
        String username
) { }
