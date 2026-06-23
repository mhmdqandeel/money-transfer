package com.progressoft.aiva.induction.money.transfer.core.account.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.function.AccountLoader;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class SpringCsvAccountLoader implements AccountLoader {

    private final String content;
    private final AccountDao accountDao;


    @Override
    public void load() { content.lines()
            .map(line -> line.split(","))
            .forEach(values -> {

                String accountNumber = values[0].trim();
                BigDecimal balance = new BigDecimal(values[1].trim());

                if (!accountDao.existsByAccountNumber(accountNumber)) {

                    accountDao.save(
                            accountDao.creator()
                                    .accountNumber(accountNumber)
                                    .balance(balance)
                                    .currency("JOD")
                                    .create()
                    );
                }
            });
    }
}