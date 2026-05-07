package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.fake.FakeTransactionIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryTransactionDaoTest {
    private List<TransactionIdentity> transactionStorage;
    private TransactionDao transactionDao;

    @BeforeEach
    void transactionsSetup() {
        transactionStorage = new ArrayList<>();
        transactionDao = new InMemoryTransactionDao(transactionStorage);

    }

    @Test
    void givenTransaction_whenSave_thenAdd() {
        TransactionIdentity transactionEntity = new FakeTransactionIdentityImpl(
                UUID.randomUUID().toString(),
                new FakeAccountIdentityImpl(UUID.randomUUID().toString(),
                        "112233445566",
                        BigDecimal.TEN,
                        "JOD",
                        Instant.now()),
                new BigDecimal("100"),
                BeneficiaryType.MOBILE_NUMBER,
                "0799999999",
                Instant.now()


        );

        transactionDao.save(transactionEntity);
        assertEquals(1, transactionStorage.size());
        TransactionIdentity addedTransaction = transactionStorage.getFirst();
        assertEquals(transactionEntity, addedTransaction);
        assertSame(transactionEntity, addedTransaction);


    }

    @Test
    void givenUpdatedTransactionIdentity_WhenSave_thenUpdateExisting() {
        TransactionIdentity originalTransaction = new FakeTransactionIdentityImpl(
                UUID.randomUUID().toString(),
                new FakeAccountIdentityImpl(UUID.randomUUID().toString(),
                        "112233445566",
                        BigDecimal.TEN,
                        "JOD",
                        Instant.now()),
                new BigDecimal("100"),
                BeneficiaryType.MOBILE_NUMBER,
                "0799999999",
                Instant.now()

        );
        TransactionIdentity updatedTransaction = new FakeTransactionIdentityImpl(
                originalTransaction.getUuid(),
                new FakeAccountIdentityImpl(UUID.randomUUID().toString(),
                        "112233445566",
                        BigDecimal.TEN,
                        "JOD",
                        Instant.now()),
                new BigDecimal("90"),
                BeneficiaryType.MOBILE_NUMBER,
                "0799999990",
                Instant.now()

        );

        transactionDao.save(originalTransaction);
        transactionDao.save(updatedTransaction);

        assertEquals(1, transactionStorage.size());
        TransactionIdentity savedTransaction = transactionStorage.getFirst();
        assertEquals(updatedTransaction, savedTransaction);

    }

    @Test
    void givenEmptyTransactionDao_whenFind_thenReturnEmptyOptional() {
        Optional<TransactionIdentity> transaction = transactionDao.find("Not existing value");
        assertEquals(Optional.empty(), transaction);
        assertTrue(transaction.isEmpty());
    }

    @Test
    void givenTransactionDaoWithOneTransaction_whenFind_thenReturnTheElement() {
        TransactionIdentity transaction = new FakeTransactionIdentityImpl(
                UUID.randomUUID().toString(),
                new FakeAccountIdentityImpl(UUID.randomUUID().toString(),
                        "112233445566",
                        BigDecimal.TEN,
                        "JOD",
                        Instant.now()),
                new BigDecimal("90"),
                BeneficiaryType.MOBILE_NUMBER,
                "0799999990",
                Instant.now()
        );

        transactionDao.save(transaction);

        Optional<TransactionIdentity> retrievedTransaction = transactionDao.find(transaction.getUuid());

        assertTrue(retrievedTransaction.isPresent());
        assertEquals(transaction, retrievedTransaction.get());
    }


}