package com.adam.user.application.command;

public record ChangePasswordCommand(
        String password,
        String username
) { }
