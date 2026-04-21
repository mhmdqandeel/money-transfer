package com.progressoft.aiva.induction.money.transfer.core.account.usecase.fakes;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
public class FakeAccountDao implements AccountDao {

    private final List<AccountEntity> savedAccounts;
    private int findByAccountNumberCounter;
    private String findByAccountNumberArg;


    public FakeAccountDao() {
        savedAccounts = new ArrayList<>();
    }

    public FakeAccountDao(List<AccountEntity> savedAccounts) {
        this.savedAccounts = savedAccounts;
    }


    @Override
    public AccountEntity save(AccountEntity accountEntity) {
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
