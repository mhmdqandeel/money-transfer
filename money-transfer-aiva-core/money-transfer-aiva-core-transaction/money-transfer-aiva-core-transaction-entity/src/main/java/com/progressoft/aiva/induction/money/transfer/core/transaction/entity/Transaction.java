package com.progressoft.aiva.induction.money.transfer.core.transaction.entity;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.Account;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.entity.BaseEntity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "Transactions")
@AllArgsConstructor
@NoArgsConstructor
public class Transaction extends BaseEntity implements TransactionIdentity {

    @ManyToOne
    private Account debitAccount;
    private BigDecimal amount;
    private BeneficiaryType beneficiaryType;
    private String beneficiaryValue;

    public Transaction(String uuid,
                       Account debitAccount,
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
