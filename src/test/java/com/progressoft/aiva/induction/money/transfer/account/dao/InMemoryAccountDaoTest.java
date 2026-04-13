package com.progressoft.aiva.induction.money.transfer.account.dao;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:39, Monday, 4/13/26**
 */
class InMemoryAccountDaoTest {


    @Test
    void givenAccountEntity_WhenSave_thenAdd() {
        AccountEntity accountEntity = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD"
        );

        List<AccountEntity> accountStorage = new ArrayList<>();
        AccountDao accountDao = new InMemoryAccountDao(accountStorage);

        accountDao.save(accountEntity);


        assertEquals(1, accountStorage.size());
        AccountEntity savedEntity = accountStorage.getFirst();
        assertEquals(accountEntity, savedEntity);
        assertSame(accountEntity, savedEntity);

    }

    @Test
    void givenUpdatedAccountEntity_WhenSave_thenUpdateExisting() {
        AccountEntity originalAccount = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD"
        );

        AccountEntity updatedAccount = new AccountEntity(
                originalAccount.getUuid(),
                "112238445566",
                BigDecimal.ONE,
                "USD"
        );

        List<AccountEntity> accountStorage = new ArrayList<>();
        AccountDao accountDao = new InMemoryAccountDao(accountStorage);

        accountDao.save(originalAccount);
        accountDao.save(updatedAccount);

        assertEquals(1, accountStorage.size());
        AccountEntity savedEntity = accountStorage.getFirst();
        assertEquals(updatedAccount, savedEntity);
        assertSame(updatedAccount, savedEntity);

    }



}