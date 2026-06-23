package com.progressoft.aiva.induction.money.transfer.core.account.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.function.AccountLoader;
import com.progressoft.aiva.induction.money.transfer.core.account.function.impl.dto.AccountDto;
import com.progressoft.aiva.induction.money.transfer.core.account.function.impl.dto.AccountLoaderResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RestCsvAccountLoader implements AccountLoader {

    private final AccountDao accountDao;
    private final AccountLoaderResponse accountLoaderResponse;

    @Override
    public void load() {

        accountLoaderResponse.accountDtos()
                .forEach(this::saveIfNotExists);
    }

    private void saveIfNotExists(AccountDto accountDto) {

        if (!accountDao.existsByAccountNumber(accountDto.accountNumber())) {

            accountDao.save(
                    accountDao.creator()
                            .accountNumber(accountDto.accountNumber())
                            .balance(accountDto.balance())
                            .currency(accountDto.currency())
                            .create()
            );
        }
    }
}