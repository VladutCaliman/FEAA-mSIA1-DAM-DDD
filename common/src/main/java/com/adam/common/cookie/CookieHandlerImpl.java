package com.adam.common.cookie;

import com.adam.common.cookie.exception.NotLoggedInException;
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
                .secure(false)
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
                .secure(false)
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
        throw new NotLoggedInException("Please log in to use this endpoint.");
    }
}
