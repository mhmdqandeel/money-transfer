package com.progressoft.aiva.induction.money.transfer.core.account.dao;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Updater;

import java.math.BigDecimal;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:38, Monday, 4/27/26**
 */
public interface AccountUpdater extends Updater<AccountIdentity> {
    AccountUpdater balance(BigDecimal balance);
}
