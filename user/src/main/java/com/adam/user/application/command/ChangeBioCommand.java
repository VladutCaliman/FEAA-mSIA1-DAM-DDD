package com.adam.user.application.command;

public record ChangeBioCommand(
        String bio,
        String username
) { }
