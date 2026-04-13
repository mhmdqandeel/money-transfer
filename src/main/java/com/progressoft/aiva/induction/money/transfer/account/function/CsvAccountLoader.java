package com.progressoft.aiva.induction.money.transfer.account.function;

import com.progressoft.aiva.induction.money.transfer.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import lombok.RequiredArgsConstructor;

import java.nio.file.Path;
import java.util.List;

@RequiredArgsConstructor
public class CsvAccountLoader implements AccountLoader {
    private final Path accountsFile;
    private final AccountDao accountDao;

    @Override
    public void load() {

    }
}
