package com.progressoft.aiva.induction.money.transfer.account.dao;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import lombok.AllArgsConstructor;

import java.sql.Connection;
import java.util.Optional;

@AllArgsConstructor
public class DatabaseAccountDao implements AccountDao {

    private final Connection connection;

    @Override
    public AccountEntity save(AccountEntity accountEntity) {
        return null;
    }

    @Override
    public Optional<AccountEntity> find(String uuid) {
        return Optional.empty();
    }
}
