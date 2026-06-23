package com.progressoft.aiva.induction.money.transfer.presentation.web.exception.handler;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String error,
        String message
) {}