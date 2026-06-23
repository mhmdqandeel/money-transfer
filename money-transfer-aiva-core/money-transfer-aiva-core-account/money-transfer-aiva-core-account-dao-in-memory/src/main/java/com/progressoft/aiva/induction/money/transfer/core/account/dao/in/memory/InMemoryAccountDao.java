package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;


import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountCreator;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountUpdater;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.Account;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class InMemoryAccountDao implements AccountDao {

    private final List<AccountIdentity> accounts;

    public InMemoryAccountDao(List<AccountIdentity> accountEntities) {
        this.accounts = accountEntities;
    }

    @Override
    public AccountIdentity save(AccountIdentity accountEntity) {
        accounts.removeIf(account -> account.getUuid().equals(accountEntity.getUuid()));
        accounts.add(accountEntity);
        return accountEntity;
    }

    @Override
    public Optional<AccountIdentity> find(String uuid) {
        return accounts.stream()
                .filter(accountEntity -> accountEntity.getUuid().equals(uuid))
                .findFirst();
    }

    @Override
    public Optional<AccountIdentity> findByAccountNumber(String accountNumber) {
        return accounts.stream()
                .filter(account -> account.getAccountNumber().equals(accountNumber))
                .findFirst();
    }

    @Override
    public boolean existsByAccountNumber(String accountNumber) {
        return false;
    }

    @Override
    public List<AccountIdentity> findAll() {
        return Collections.unmodifiableList(accounts);
    }

    @Override
    public AccountCreator creator() {
        return new AccountCreatorImpl();
    }

    @Override
    public AccountUpdater updater(AccountIdentity identity) {
        return new AccountUpdaterImpl(((Account) identity));
    }
}
