package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountUpdater;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:39, Monday, 4/27/26**
 */
@AllArgsConstructor
public class AccountUpdaterImpl implements AccountUpdater {

    private final AccountEntity entity;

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
