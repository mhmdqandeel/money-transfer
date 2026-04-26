package com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request;

import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;

import java.math.BigDecimal;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
public record MakeTransactionRequest(
        String debitAccountNo,
        String beneficiaryValue,
        BeneficiaryType beneficiaryType,
        BigDecimal amount
) {
}
