package com.progressoft.aiva.induction.money.transfer.account.function;

import com.progressoft.aiva.induction.money.transfer.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import lombok.RequiredArgsConstructor;
import lombok.val;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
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
