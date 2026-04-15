package com.progressoft.aiva.induction.money.transfer.transaction.entity;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author By **Saif Al-Naimat**
 * @at **12:42, Wednesday, 4/15/26**
 */
@Data
public class Transaction {
    private final String uuid;
    private final AccountEntity debitAccount;
    private final BigDecimal amount;
    private final String beneficiaryType;
    private final String beneficiaryValue;
    private final Instant createdAt;
}
