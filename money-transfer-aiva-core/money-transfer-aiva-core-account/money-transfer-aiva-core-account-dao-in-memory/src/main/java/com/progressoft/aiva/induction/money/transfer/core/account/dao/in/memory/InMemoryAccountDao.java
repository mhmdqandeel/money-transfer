package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;


import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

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

    @Override
    public Optional<AccountEntity> findByUuid(String uuid) {
        return accounts.stream()
                .filter(accountEntity -> accountEntity.getUuid().equals(uuid))
                .findFirst();
    }

    @Override
    public Optional<AccountEntity> findByAccountNumber(String accountNumber) {
        return accounts.stream()
                .filter(account -> account.getAccountNumber().equals(accountNumber))
                .findFirst();
    }

    @Override
    public List<AccountEntity> findAll() {
        return Collections.unmodifiableList(accounts);
    }
}
