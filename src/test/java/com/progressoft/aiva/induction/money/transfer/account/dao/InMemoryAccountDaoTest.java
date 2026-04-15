package com.progressoft.aiva.induction.money.transfer.account.dao;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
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
 * @at **11:39, Monday, 4/13/26**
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
    void givenEmptyAccountDao_whenFind_thenReturnEmptyOptional() {
        Optional<AccountEntity> account = accountDao.find("Not existing value");

        assertEquals(Optional.empty(), account);
        assertTrue(account.isEmpty());
    }

    @Test
    void givenAccountDaoWithOneAccount_whenFind_thenReturnTheElement() {
        AccountEntity account = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        accountDao.save(account);

        Optional<AccountEntity> retrievedAccount = accountDao.find(account.getUuid());

        assertTrue(retrievedAccount.isPresent());
        assertEquals(account, retrievedAccount.get());
    }

    @Test
    void givenAccountDaoWithMultipleAccounts_whenFindAll_thenReturnElements() {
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

}
