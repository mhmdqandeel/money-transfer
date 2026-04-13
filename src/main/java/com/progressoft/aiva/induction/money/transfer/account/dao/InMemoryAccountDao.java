package com.progressoft.aiva.induction.money.transfer.account.dao;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;

import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:38, Monday, 4/13/26**
 */
public class InMemoryAccountDao implements AccountDao {

    private final List<AccountEntity> accounts;

    public InMemoryAccountDao(List<AccountEntity> accountEntities) {
        this.accounts = accountEntities;
    }

    @Override
    public AccountEntity save(AccountEntity accountEntity) {
        accounts.removeIf(account -> account.getUuid().equals(accountEntity.getUuid()));
        accounts.add(accountEntity);
        return accountEntity;
    }
}
