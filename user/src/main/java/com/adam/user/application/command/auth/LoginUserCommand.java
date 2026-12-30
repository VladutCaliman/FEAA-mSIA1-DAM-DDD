package com.adam.user.application.command.auth;

public record LoginUserCommand(
    String username,
    String password
) { }
