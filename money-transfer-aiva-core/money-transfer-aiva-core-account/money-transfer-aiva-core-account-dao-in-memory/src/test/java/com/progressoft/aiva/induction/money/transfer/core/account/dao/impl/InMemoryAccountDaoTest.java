package com.progressoft.aiva.induction.money.transfer.core.account.dao.impl;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory.InMemoryAccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author By **Saif Al-Naimat**
 * @at **12:34, Tuesday, 4/21/26**
 */
class InMemoryAccountDaoTest {

    private List<AccountEntity> accountStorage;
    private AccountDao accountDao;

    @BeforeEach
    void setupAccountDao() {
        accountStorage = new ArrayList<>();
        accountDao = new InMemoryAccountDao(accountStorage);
    }

    @Test
    void givenAccountEntity_WhenSave_thenAdd() {
        AccountEntity accountEntity = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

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
                "JOD",
                Instant.now()
        );

        AccountEntity updatedAccount = new AccountEntity(
                originalAccount.getUuid(),
                "112238445566",
                BigDecimal.ONE,
                "USD",
                Instant.now()
        );

        accountDao.save(originalAccount);
        accountDao.save(updatedAccount);

        assertEquals(1, accountStorage.size());
        AccountEntity savedEntity = accountStorage.getFirst();
        assertEquals(updatedAccount, savedEntity);
        assertSame(updatedAccount, savedEntity);

    }

    @Test
    void givenEmptyAccountDao_whenFindByUuid_thenReturnEmptyOptional() {
        Optional<AccountEntity> account = accountDao.findByUuid("Not existing value");

        assertEquals(Optional.empty(), account);
        assertTrue(account.isEmpty());
    }

    @Test
    void givenAccountDaoWithOneAccount_whenFindByUuid_thenReturnTheElement() {
        AccountEntity account = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        accountDao.save(account);

        Optional<AccountEntity> retrievedAccount = accountDao.findByUuid(account.getUuid());

        assertTrue(retrievedAccount.isPresent());
        assertEquals(account, retrievedAccount.get());
    }

    @Test
    void givenAccountDaoWithMultipleAccounts_whenFindByUuidAll_thenReturnElements() {
        AccountEntity account = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );
        AccountEntity account2 = new AccountEntity(
                UUID.randomUUID().toString(),
                "112999996",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        accountDao.save(account);
        accountDao.save(account2);

        List<AccountEntity> retrievedAccounts = accountDao.findAll();

        assertEquals(List.of(account, account2), retrievedAccounts);
    }

    @Test
    void givenNonExistingAccount_whenFindByAccountNumber_thenReturnEmptyOptional() {
        Optional<AccountEntity> accountEntity = accountDao.findByAccountNumber("123");
        assertTrue(accountEntity.isEmpty());
    }

    @Test
    void givenExistingAccount_whenFindByAccountNumber_thenReturnAccountEntity() {
        AccountEntity account = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        accountDao.save(account);
        Optional<AccountEntity> accountEntity = accountDao.findByAccountNumber("112233445566");

        assertTrue(accountEntity.isPresent());
        assertEquals(account, accountEntity.get());

    }

}
