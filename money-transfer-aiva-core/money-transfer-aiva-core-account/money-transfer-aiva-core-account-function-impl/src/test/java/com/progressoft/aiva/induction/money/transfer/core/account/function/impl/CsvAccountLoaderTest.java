package com.progressoft.aiva.induction.money.transfer.core.account.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountCreator;
import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.function.AccountLoader;
import com.progressoft.aiva.induction.money.transfer.core.account.function.impl.fakes.FakeAccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import lombok.val;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CsvAccountLoaderTest {

    @Test
    void givenCsvAccountLoader_whenLoad_ThenAccountLoaded() throws IOException, URISyntaxException {
        // Load test account.csv and map to account entities and count them.
        Path accountsFile = Paths.get(CsvAccountLoaderTest.class.getClassLoader().getResource("TestAccounts.csv").toURI());

        FakeAccountDao accountDao = new FakeAccountDao();
        AccountCreator creator = accountDao.creator(); // TODO CHECK CALLS


        val accountEntities = Files.readAllLines(accountsFile)
                .stream()
                .map(line -> line.split(","))
                .map(values -> new FakeAccountIdentityImpl(UUID.randomUUID().toString(),
                        values[0],
                        new BigDecimal(values[1]),
                        "JOD",
                        Instant.now()))
                .toList();

        AccountLoader accountLoader = new CsvAccountLoader(accountsFile, accountDao);
        accountLoader.load();
        assertEquals(accountEntities.size(), accountDao.getSaveCounter());
        assertTrue(allEqualsWithoutID(accountEntities, accountDao.getSavedAccounts()));

    }

    private boolean allEqualsWithoutID(List<FakeAccountIdentityImpl> expected, List<AccountIdentity> actual) {
        for (AccountIdentity expectedAccount : expected) {
            List<AccountIdentity> actualAccounts = new ArrayList<>(actual);
            boolean removed = actualAccounts.removeIf(accountEntity ->
                    accountEntity.getAccountNumber().equals(expectedAccount.getAccountNumber())
            && accountEntity.getCurrency().equals(expectedAccount.getCurrency())
            && accountEntity.getBalance().equals(expectedAccount.getBalance()));
            if (!removed)
                return false;
        }
        return true;
    }

}