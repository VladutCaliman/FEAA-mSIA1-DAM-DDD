package com.adam.common.security;

import java.util.Map;

public interface TokenProvider {
    String generateTokenFrom(TokenData tokenData);
    Map<String, Object> extractClaimsFrom(String jwt);
}
