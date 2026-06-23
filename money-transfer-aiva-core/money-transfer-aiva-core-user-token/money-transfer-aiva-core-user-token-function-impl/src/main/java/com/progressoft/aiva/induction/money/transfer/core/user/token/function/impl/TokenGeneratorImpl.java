package com.progressoft.aiva.induction.money.transfer.core.user.token.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenGenerator;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.dto.TokenPayload;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

public class TokenGeneratorImpl implements TokenGenerator {

    private final SecretKey secretKey;

    public TokenGeneratorImpl(String secret) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes());
    }

    @Override
    public String generate(TokenPayload payload) {
        return Jwts.builder()
                .subject(payload.username())
                .claim("role", payload.role())
                .claim("id", payload.accessTokenId())
                .expiration(Date.from(
                        payload.expiryDate()
                                .atZone(java.time.ZoneId.systemDefault())
                                .toInstant()))
                .issuedAt(new Date())
                .signWith(secretKey)
                .compact();
    }
}
