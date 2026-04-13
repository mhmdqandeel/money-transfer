package com.progressoft.aiva.induction.money.transfer.account.function;

import com.progressoft.aiva.induction.money.transfer.account.function.fakes.FakeAccountDao;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CsvAccountLoaderTest {

    @Test
    @Disabled
    void givenCsvAccountLoader_whenLoad_ThenAccountLoaded() {
        // Load test account.csv and map to account entities and count them.
        FakeAccountDao accountDao = new FakeAccountDao();
        AccountLoader accountLoader = new CsvAccountLoader(Path.of("./TestAccounts.csv"), accountDao);
        accountLoader.load();
        assertEquals(7, accountDao.getSaveCounter());
        assertTrue(List.of().containsAll(accountDao.getSavedAccounts()));
    }

}