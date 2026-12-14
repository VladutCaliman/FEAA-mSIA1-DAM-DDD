package com.adam.common.token;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

public final class JWTokenProvider implements TokenProvider {
    private final SecretKey secretKey;
    private final long expiration;

    public JWTokenProvider(
            String secret,
            long expiration) {

        this.secretKey = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );

        this.expiration = expiration;
    }

    @Override public final String generateTokenFrom(TokenData data) {
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(data.id())
                .claim("username", data.username())
                .claim("role", data.role())

                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusMillis(expiration)))
                .signWith(secretKey)
                .compact();
    }

    @Override public final Map<String, Object> extractDataFrom(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
