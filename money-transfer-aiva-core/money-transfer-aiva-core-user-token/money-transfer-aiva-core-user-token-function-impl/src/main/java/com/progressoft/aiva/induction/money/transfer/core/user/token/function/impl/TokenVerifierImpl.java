package com.progressoft.aiva.induction.money.transfer.core.user.token.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.UnauthorizedException;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenVerifier;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.impl.errors.UserTokenErrors;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

public class TokenVerifierImpl implements TokenVerifier {

    private final SecretKey secretKey;

    public TokenVerifierImpl(String secret) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes());
    }

    @Override
    public String verify(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            return claims.get("id", String.class);

        } catch (ExpiredJwtException ex) {
            throw new UnauthorizedException(UserTokenErrors.EXPIRED_TOKEN);

        } catch (JwtException ex) {
            throw new UnauthorizedException(UserTokenErrors.INVALID_TOKEN);
        }
    }
}