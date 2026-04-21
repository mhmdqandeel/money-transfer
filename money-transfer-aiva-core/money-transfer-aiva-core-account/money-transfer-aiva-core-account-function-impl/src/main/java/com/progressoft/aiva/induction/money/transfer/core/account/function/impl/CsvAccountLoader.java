package com.progressoft.aiva.induction.money.transfer.core.account.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.function.AccountLoader;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.UUID;

@RequiredArgsConstructor
public class CsvAccountLoader implements AccountLoader {
    private final Path accountsFile;
    private final AccountDao accountDao;

    @Override
    public void load() {
        try {
            Files.readAllLines(accountsFile)
                    .stream()
                    .map(line -> line.split(","))
                    .map(values -> new AccountEntity(UUID.randomUUID().toString(),
                            values[0],
                            new BigDecimal(values[1]),
                            "JOD",
                            Instant.now()))
                    .forEach(accountDao::save);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
