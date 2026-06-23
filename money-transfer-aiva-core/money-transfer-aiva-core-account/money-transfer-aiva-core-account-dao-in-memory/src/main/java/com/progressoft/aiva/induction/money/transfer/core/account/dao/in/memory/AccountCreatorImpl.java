package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountCreator;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.Account;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class AccountCreatorImpl implements AccountCreator {
    private String accountNumber;
    private BigDecimal balance;
    private String currency;

    @Override
    public AccountCreator accountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
        return this;
    }

    @Override
    public AccountCreator balance(BigDecimal balance) {
        this.balance = balance;
        return this;
    }

    @Override
    public AccountCreator currency(String currency) {
        this.currency = currency;
        return this;
    }

    @Override
    public AccountIdentity create() {
        return new Account(UUID.randomUUID().toString(),
                accountNumber,
                balance,
                currency,
                Instant.now());
    }
}
