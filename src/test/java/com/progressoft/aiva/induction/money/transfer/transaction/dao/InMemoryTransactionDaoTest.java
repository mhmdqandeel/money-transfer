package com.progressoft.aiva.induction.money.transfer.transaction.dao;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.transaction.entity.TransactionEntity;
import com.progressoft.aiva.induction.money.transfer.transaction.entity.embedded.BeneficiaryType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class InMemoryTransactionDaoTest {
    private List<TransactionEntity> transactionStorage;
    private TransactionDao transactionDao;

    @BeforeEach
    void transactionsSetup() {
        transactionStorage = new ArrayList<>();
        transactionDao = new InMemoryTransactionDao(transactionStorage);

    }

    @Test
    void givenTransaction_whenSave_thenAdd() {
        TransactionEntity transactionEntity = new TransactionEntity(
                UUID.randomUUID().toString(),
                new AccountEntity(UUID.randomUUID().toString(),
                        "112233445566",
                        BigDecimal.TEN,
                        "JOD",
                        Instant.now()),
                new BigDecimal("100"),
                BeneficiaryType.PHONE_NUMBER,
                "0799999999",
                Instant.now()


        );

        transactionDao.save(transactionEntity);
        assertEquals(1, transactionStorage.size());
        TransactionEntity addedTransaction = transactionStorage.get(0);
        assertEquals(transactionEntity, addedTransaction);
        assertSame(transactionEntity, addedTransaction);


    }

    @Test
    void givenUpdatedTransactionEntity_WhenSave_thenUpdateExisting() {
        TransactionEntity originalTransaction = new TransactionEntity(
                UUID.randomUUID().toString(),
                new AccountEntity(UUID.randomUUID().toString(),
                        "112233445566",
                        BigDecimal.TEN,
                        "JOD",
                        Instant.now()),
                new BigDecimal("100"),
                BeneficiaryType.PHONE_NUMBER,
                "0799999999",
                Instant.now()

        );
        TransactionEntity updatedTransaction = new TransactionEntity(
                originalTransaction.getUuid(),
                new AccountEntity(UUID.randomUUID().toString(),
                        "112233445566",
                        BigDecimal.TEN,
                        "JOD",
                        Instant.now()),
                new BigDecimal("90"),
                BeneficiaryType.PHONE_NUMBER,
                "0799999990",
                Instant.now()

        );

        transactionDao.save(originalTransaction);
        transactionDao.save(updatedTransaction);

        assertEquals(1, transactionStorage.size());
        TransactionEntity savedTransaction = transactionStorage.get(0);
        assertEquals(updatedTransaction, savedTransaction);

    }

}