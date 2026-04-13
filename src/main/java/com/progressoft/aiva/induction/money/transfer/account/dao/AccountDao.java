package com.progressoft.aiva.induction.money.transfer.account.dao;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;

import java.util.Optional;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:36, Monday, 4/13/26**
 */
public interface AccountDao {
    // CRUD

    AccountEntity save(AccountEntity accountEntity);

    Optional<AccountEntity> find(String uuid);
}
