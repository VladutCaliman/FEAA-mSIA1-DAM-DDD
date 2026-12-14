package com.adam.common.cookie;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseCookie;

import java.time.Duration;

public final class CookieHandlerImpl implements CookieHandler {
    private final String cookieName;
    private final Long tokenExpirationMs;

    public CookieHandlerImpl(Long tokenExpirationMs) {
        this.cookieName = "access-token";
        this.tokenExpirationMs = tokenExpirationMs;
    }

    @Override public final String nullCookieString() {
        return ResponseCookie.
                from(cookieName, "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build()
                .toString();
    }

    @Override public final String createCookieString(String token) {
        return ResponseCookie
                .from(cookieName, token)
                .httpOnly(true)
                .secure(true)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofMillis(tokenExpirationMs))
                .build()
                .toString();
    }

    @Override public final String extractCookieString(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookieName.equals(cookie.getName())) return cookie.getValue();
            }
        }
        throw new RuntimeException("Please log in to use this endpoint.");
    }
}
