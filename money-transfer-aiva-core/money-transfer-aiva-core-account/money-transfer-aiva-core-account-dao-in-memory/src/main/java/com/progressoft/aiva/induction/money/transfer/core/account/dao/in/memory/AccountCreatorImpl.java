package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountCreator;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:23, Monday, 4/27/26**
 */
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
        return new AccountEntity(UUID.randomUUID().toString(),
                accountNumber,
                balance,
                currency,
                Instant.now());
    }
}
