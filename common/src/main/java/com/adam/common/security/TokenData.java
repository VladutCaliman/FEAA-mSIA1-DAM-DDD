package com.adam.common.security;

public record TokenData(
        String id,
        String username,
        String role
) {}
