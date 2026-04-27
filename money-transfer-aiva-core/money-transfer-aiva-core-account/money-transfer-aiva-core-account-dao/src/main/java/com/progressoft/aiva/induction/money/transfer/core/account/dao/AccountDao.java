package com.progressoft.aiva.induction.money.transfer.core.account.dao;


import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Dao;

import java.util.Optional;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:36, Monday, 4/13/26**
 */
public interface AccountDao extends Dao<AccountIdentity, AccountCreator, AccountUpdater> {

    Optional<AccountIdentity> findByAccountNumber(String accountNumber);
}
