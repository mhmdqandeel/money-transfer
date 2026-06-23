package com.progressoft.aiva.induction.money.transfer.core.account.usecase.fakes;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountCreator;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountUpdater;
import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountUpdaterImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountCreatorImpl;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
public class FakeAccountDao implements AccountDao {

    private final List<AccountIdentity> savedAccounts;
    private int findByAccountNumberCounter;
    private String findByAccountNumberArg;


    public FakeAccountDao() {
        savedAccounts = new ArrayList<>();
    }

    public FakeAccountDao(List<AccountIdentity> savedAccounts) {
        this.savedAccounts = savedAccounts;
    }


    @Override
    public AccountIdentity save(AccountIdentity accountEntity) {
        savedAccounts.add(accountEntity);
        return accountEntity;
    }

    @Override
    public Optional<AccountIdentity> find(String uuid) {
        return Optional.empty();
    }

    @Override
    public Optional<AccountIdentity> findByAccountNumber(String accountNumber) {
        findByAccountNumberCounter++;
        findByAccountNumberArg = accountNumber;
        return savedAccounts.stream()
                .findFirst();
    }

    @Override
    public boolean existsByAccountNumber(String accountNumber) {
        return false;
    }


    @Override
    public List<AccountIdentity> findAll() {
        return savedAccounts.stream()
                .toList();
    }

    @Override
    public AccountCreator creator() {
        return new FakeAccountCreatorImpl();
    }

    @Override
    public AccountUpdater updater(AccountIdentity identity) {
        return new FakeAccountUpdaterImpl(identity);
    }
}
