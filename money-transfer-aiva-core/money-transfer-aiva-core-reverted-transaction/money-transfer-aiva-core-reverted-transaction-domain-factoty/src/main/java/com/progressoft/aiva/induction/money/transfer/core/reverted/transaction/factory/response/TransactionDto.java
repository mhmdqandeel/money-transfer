package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response;

import java.math.BigDecimal;
import java.time.Instant;

public record TransactionDto(
        String uuid,
        String debitAccountNo,
        BigDecimal amount,
        String beneficiaryValue,
        String beneficiaryType,
        Instant createdAt,
        boolean isReverted
) {
}
