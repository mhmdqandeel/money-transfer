package com.progressoft.aiva.induction.money.transfer.account.dao;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;

import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:38, Monday, 4/13/26**
 */
public class InMemoryAccountDao implements AccountDao {

    private List<AccountEntity> accountEntities;

    public InMemoryAccountDao(List<AccountEntity> accountEntities) {
        this.accountEntities = accountEntities;
    }

    @Override
    public AccountEntity save(AccountEntity accountEntity) {
        accountEntities.add(accountEntity);
        return accountEntity;
    }
}
