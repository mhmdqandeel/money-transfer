package com.progressoft.aiva.induction.money.transfer.core.account.entity;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.entity.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author By **Saif Al-Naimat**
 * @at **10:54, Monday, 4/13/26**
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AccountEntity extends Entity implements AccountIdentity {
    private String accountNumber;
    private BigDecimal balance;
    private String currency;

    public AccountEntity(String uuid,
                         String accountNumber,
                         BigDecimal balance,
                         String currency,
                         Instant createdAt) {
        super(uuid, createdAt);
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.currency = currency;
    }
}
