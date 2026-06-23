package com.progressoft.aiva.induction.money.transfer.core.account.entity;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "accounts")
public class Account extends BaseEntity implements AccountIdentity {

    @Column(unique = true)
    private String accountNumber;
    private BigDecimal balance;
    private String currency;
    @Version
    private Long version = 0L;

    public Account(String uuid,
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