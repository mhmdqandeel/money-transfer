package com.progressoft.aiva.induction.money.transfer.core.account.fakes;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountCreator;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class FakeAccountCreatorImpl implements AccountCreator {

    public String accountNumber;
    public BigDecimal balance;
    public String currency;

    public int accountNumberCounter = 0;
    public int balanceCounter = 0;
    public int currencyCounter = 0;
    public int createCounter = 0;

    @Override
    public AccountCreator accountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
        accountNumberCounter++;
        return this;
    }

    @Override
    public AccountCreator balance(BigDecimal balance) {
        this.balance = balance;
        balanceCounter++;
        return this;
    }

    @Override
    public AccountCreator currency(String currency) {
        this.currency = currency;
        currencyCounter++;
        return this;
    }

    @Override
    public AccountIdentity create() {
        createCounter++;
        return new FakeAccountIdentityImpl(UUID.randomUUID().toString(),
                accountNumber,
                balance,
                currency,
                Instant.now());
    }

}
