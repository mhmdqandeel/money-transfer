package com.progressoft.aiva.induction.money.transfer.core.account.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountCreator;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountUpdater;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.Account;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@AllArgsConstructor
public class JpaAccountDao implements AccountDao {

    private final AccountRepository accountRepository;

    @Override
    public Optional<AccountIdentity> findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .map(Function.identity());
    }

    @Override
    public boolean existsByAccountNumber(String accountNumber) {
        return accountRepository.existsByAccountNumber(accountNumber);
    }

    @Override
    public AccountIdentity save(AccountIdentity entity) {
        return accountRepository.save((Account) entity);
    }

    @Override
    public Optional<AccountIdentity> find(String uuid) {
        return accountRepository.findById(uuid)
                .map(Function.identity());
    }

    @Override
    public List<AccountIdentity> findAll() {
        return List.copyOf(accountRepository.findAll());
    }

    @Override
    public AccountCreator creator() {
        return new AccountCreatorImpl();
    }

    @Override
    public AccountUpdater updater(AccountIdentity identity) {
        return new AccountUpdaterImpl((Account) identity);
    }
}
