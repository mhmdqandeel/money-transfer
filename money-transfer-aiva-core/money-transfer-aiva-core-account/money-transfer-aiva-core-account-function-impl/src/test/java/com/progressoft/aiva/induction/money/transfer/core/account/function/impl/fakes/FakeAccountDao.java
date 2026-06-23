package com.progressoft.aiva.induction.money.transfer.core.account.function.impl.fakes;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountCreator;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountUpdater;
import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountCreatorImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
public class FakeAccountDao implements AccountDao {

    private final List<AccountIdentity> savedAccounts;
    private int saveCounter;


    public FakeAccountDao() {
        saveCounter = 0;
        savedAccounts = new ArrayList<>();
    }

    public FakeAccountDao(List<AccountIdentity> savedAccounts) {
        saveCounter = 0;
        this.savedAccounts = savedAccounts;
    }


    @Override
    public AccountIdentity save(AccountIdentity accountEntity) {
        saveCounter++;
        savedAccounts.add(accountEntity);
        return null;
    }

    @Override
    public Optional<AccountIdentity> find(String uuid) {
        return Optional.empty();
    }

    @Override
    public Optional<AccountIdentity> findByAccountNumber(String accountNumber) {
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
        return null;
    }
}
