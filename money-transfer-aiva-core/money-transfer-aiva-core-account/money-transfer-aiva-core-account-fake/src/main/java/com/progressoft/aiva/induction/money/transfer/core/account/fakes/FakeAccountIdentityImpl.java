package com.progressoft.aiva.induction.money.transfer.core.account.fakes;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.entity.BaseEntity;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
public class FakeAccountIdentityImpl extends BaseEntity implements AccountIdentity {
    private String accountNumber;
    private BigDecimal balance;
    private String currency;

    public FakeAccountIdentityImpl(String uuid, String accountNumber, BigDecimal balance, String currency, Instant createdAt) {
        super(uuid, createdAt);
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.currency = currency;
    }
}
