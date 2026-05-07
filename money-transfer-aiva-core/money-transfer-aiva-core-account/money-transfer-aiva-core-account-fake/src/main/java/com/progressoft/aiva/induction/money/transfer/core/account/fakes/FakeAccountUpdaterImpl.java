package com.progressoft.aiva.induction.money.transfer.core.account.fakes;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountUpdater;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class FakeAccountUpdaterImpl implements AccountUpdater {

    private final AccountIdentity account;

    public BigDecimal balance;
    public int balanceCounter = 0;
    public int updateCounter = 0;

    @Override
    public AccountUpdater balance(BigDecimal balance) {
        balanceCounter++;
        this.balance = balance;
        return this;
    }

    @Override
    public AccountIdentity update() {
        updateCounter++;
        return account;
    }
}
