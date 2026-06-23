package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountUpdater;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.Account;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
public class AccountUpdaterImpl implements AccountUpdater {

    private final Account entity;

    @Override
    public AccountUpdater balance(BigDecimal balance) {
        entity.setBalance(balance);
        return this;
    }

    @Override
    public AccountIdentity update() {
        return entity;
    }
}
