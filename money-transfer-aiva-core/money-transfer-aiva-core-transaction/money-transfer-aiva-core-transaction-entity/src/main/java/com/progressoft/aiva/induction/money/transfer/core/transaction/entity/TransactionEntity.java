package com.progressoft.aiva.induction.money.transfer.core.transaction.entity;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.shared.entity.Entity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author By **Saif Al-Naimat**
 * @at **12:42, Wednesday, 4/15/26**
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TransactionEntity extends Entity {
    private final AccountEntity debitAccount;
    private final BigDecimal amount;
    private final BeneficiaryType beneficiaryType;
    private final String beneficiaryValue;

    public TransactionEntity(String uuid,
                             AccountEntity debitAccount,
                             BigDecimal amount,
                             BeneficiaryType beneficiaryType,
                             String beneficiaryValue,
                             Instant createdAt) {
        super(uuid, createdAt);
        this.debitAccount = debitAccount;
        this.amount = amount;
        this.beneficiaryType = beneficiaryType;
        this.beneficiaryValue = beneficiaryValue;
    }
}
