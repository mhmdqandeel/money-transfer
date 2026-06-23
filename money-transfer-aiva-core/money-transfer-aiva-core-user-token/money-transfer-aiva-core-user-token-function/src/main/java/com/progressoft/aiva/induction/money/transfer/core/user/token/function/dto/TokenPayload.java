package com.progressoft.aiva.induction.money.transfer.core.user.token.function.dto;

import java.time.LocalDateTime;

public record TokenPayload(
        String accessTokenId,
        String username,
        String role,
        LocalDateTime expiryDate
) {
}