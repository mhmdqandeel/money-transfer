package com.progressoft.aiva.induction.money.transfer.core.account.dao;


import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;

import java.util.List;
import java.util.Optional;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:36, Monday, 4/13/26**
 */
public interface AccountDao {

    AccountEntity save(AccountEntity accountEntity);

    Optional<AccountEntity> findByUuid(String uuid);

    Optional<AccountEntity> findByAccountNumber(String accountNumber);

    List<AccountEntity> findAll();

}
