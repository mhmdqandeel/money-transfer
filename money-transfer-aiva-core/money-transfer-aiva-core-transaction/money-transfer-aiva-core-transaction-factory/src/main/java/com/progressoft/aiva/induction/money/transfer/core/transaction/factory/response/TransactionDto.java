package com.progressoft.aiva.induction.money.transfer.core.transaction.factory.response;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:06, Sunday, 4/26/26**
 */
public record TransactionDto(
        String uuid,
        String debitAccountNo,
        BigDecimal amount,
        String beneficiaryValue,
        String beneficiaryType,
        Instant createdAt
) {
}
