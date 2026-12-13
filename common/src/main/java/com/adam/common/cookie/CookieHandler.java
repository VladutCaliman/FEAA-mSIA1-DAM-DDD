package com.adam.common.cookie;

import jakarta.servlet.http.HttpServletRequest;

public interface CookieHandler {
    public String createCookieString(String token);
    public String extractCookieString(HttpServletRequest request);
    public String nullCookieString();
}
