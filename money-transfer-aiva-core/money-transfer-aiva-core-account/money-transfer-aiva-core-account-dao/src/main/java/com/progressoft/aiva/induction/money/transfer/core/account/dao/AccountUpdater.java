package com.progressoft.aiva.induction.money.transfer.core.account.dao;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Updater;

import java.math.BigDecimal;

public interface AccountUpdater extends Updater<AccountIdentity> {
    AccountUpdater balance(BigDecimal balance);
}