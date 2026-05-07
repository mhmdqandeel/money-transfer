package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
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

    private List<AccountIdentity> accountStorage;
    private InMemoryAccountDao accountDao;

    @BeforeEach
    void setupAccountDao() {
        accountStorage = new ArrayList<>();
        accountDao = new InMemoryAccountDao(accountStorage);
    }

    @Test
    void givenAccountEntity_WhenSave_thenAdd() {
        FakeAccountIdentityImpl accountEntity = new FakeAccountIdentityImpl(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        accountDao.save(accountEntity);


        assertEquals(1, accountStorage.size());
        AccountIdentity savedEntity = accountStorage.getFirst();
        assertEquals(accountEntity, savedEntity);
        assertSame(accountEntity, savedEntity);

    }

    @Test
    void givenUpdatedFakeAccountIdentityImpl_WhenSave_thenUpdateExisting() {
        FakeAccountIdentityImpl originalAccount = new FakeAccountIdentityImpl(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        FakeAccountIdentityImpl updatedAccount = new FakeAccountIdentityImpl(
                originalAccount.getUuid(),
                "112238445566",
                BigDecimal.ONE,
                "USD",
                Instant.now()
        );

        accountDao.save(originalAccount);
        accountDao.save(updatedAccount);

        assertEquals(1, accountStorage.size());
        AccountIdentity savedEntity = accountStorage.getFirst();
        assertEquals(updatedAccount, savedEntity);
        assertSame(updatedAccount, savedEntity);

    }

    @Test
    void givenEmptyAccountDao_whenFind_thenReturnEmptyOptional() {
        Optional<AccountIdentity> account = accountDao.find("Not existing value");

        assertEquals(Optional.empty(), account);
        assertTrue(account.isEmpty());
    }

    @Test
    void givenAccountDaoWithOneAccount_whenFind_thenReturnTheElement() {
        FakeAccountIdentityImpl account = new FakeAccountIdentityImpl(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        accountDao.save(account);

        Optional<AccountIdentity> retrievedAccount = accountDao.find(account.getUuid());

        assertTrue(retrievedAccount.isPresent());
        assertEquals(account, retrievedAccount.get());
    }

    @Test
    void givenAccountDaoWithMultipleAccounts_whenFindAll_thenReturnElements() {
        FakeAccountIdentityImpl account = new FakeAccountIdentityImpl(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );
        FakeAccountIdentityImpl account2 = new FakeAccountIdentityImpl(
                UUID.randomUUID().toString(),
                "112999996",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        accountDao.save(account);
        accountDao.save(account2);

        List<AccountIdentity> retrievedAccounts = accountDao.findAll();

        assertEquals(List.of(account, account2), retrievedAccounts);
    }

    @Test
    void givenNonExistingAccount_whenFindByAccountNumber_thenReturnEmptyOptional() {
        Optional<AccountIdentity> accountEntity = accountDao.findByAccountNumber("123");
        assertTrue(accountEntity.isEmpty());
    }

    @Test
    void givenExistingAccount_whenFindByAccountNumber_thenReturnFakeAccountIdentityImpl() {
        FakeAccountIdentityImpl account = new FakeAccountIdentityImpl(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        accountDao.save(account);
        Optional<AccountIdentity> accountEntity = accountDao.findByAccountNumber("112233445566");

        assertTrue(accountEntity.isPresent());
        assertEquals(account, accountEntity.get());

    }

}
