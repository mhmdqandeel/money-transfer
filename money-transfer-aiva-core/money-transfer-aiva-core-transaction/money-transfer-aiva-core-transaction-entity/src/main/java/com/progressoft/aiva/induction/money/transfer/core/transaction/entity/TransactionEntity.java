package com.progressoft.aiva.induction.money.transfer.core.transaction.entity;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author By **Saif Al-Naimat**
 * @at **12:42, Wednesday, 4/15/26**
 */
@Data
public class TransactionEntity {
    private final String uuid;
    private final AccountEntity debitAccount;
    private final BigDecimal amount;
    private final BeneficiaryType beneficiaryType;
    private final String beneficiaryValue;
    private final Instant createdAt;
}
