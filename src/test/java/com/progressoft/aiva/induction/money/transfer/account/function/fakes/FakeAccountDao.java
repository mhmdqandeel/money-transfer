package com.progressoft.aiva.induction.money.transfer.account.function.fakes;

import com.progressoft.aiva.induction.money.transfer.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
public class FakeAccountDao implements AccountDao {

    private final List<AccountEntity> savedAccounts;
    private int saveCounter;
    private int findByAccountNumberCounter;
    private String findByAccountNumberArg;


    public FakeAccountDao() {
        saveCounter = 0;
        savedAccounts = new ArrayList<>();
    }

    public FakeAccountDao(List<AccountEntity> savedAccounts) {
        saveCounter = 0;
        this.savedAccounts = savedAccounts;
    }


    @Override
    public AccountEntity save(AccountEntity accountEntity) {
        saveCounter++;
        savedAccounts.add(accountEntity);
        return null;
    }

    @Override
    public Optional<AccountEntity> findByUuid(String uuid) {
        return Optional.empty();
    }

    @Override
    public Optional<AccountEntity> findByAccountNumber(String accountNumber) {
        findByAccountNumberCounter++;
        findByAccountNumberArg = accountNumber;
        return savedAccounts.stream()
                .findFirst();
    }


    @Override
    public List<AccountEntity> findAll() {
        return savedAccounts.stream()
                .toList();
    }
}
