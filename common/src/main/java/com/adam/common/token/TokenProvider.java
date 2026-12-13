package com.adam.common.token;

import java.util.Map;

public interface TokenProvider {
    public String generateTokenFrom(TokenData tokenData);
    public Map<String, Object> extractDataFrom(String token);
}
