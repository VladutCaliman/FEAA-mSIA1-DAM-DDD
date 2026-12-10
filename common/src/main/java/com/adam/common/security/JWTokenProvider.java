package com.adam.common.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

public class JWTokenProvider implements TokenProvider {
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

    @Override public String generateTokenFrom(TokenData tokenData) {
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(tokenData.id())
                .claim("username", tokenData.username())
                .claim("role", tokenData.role())

                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusMillis(expiration)))
                .signWith(secretKey)
                .compact();
    }

    @Override public Map<String, Object> extractClaimsFrom(String jwt) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }
}
