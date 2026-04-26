package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.in.memory;


import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;

import java.util.List;
import java.util.Optional;

public class InMemoryTransactionDao implements TransactionDao {
    private final List<TransactionEntity> transactions;

    public InMemoryTransactionDao(List<TransactionEntity> transactions) {
        this.transactions = transactions;
    }

    @Override
    public TransactionEntity save(TransactionEntity transactionEntity) {
        transactions.removeIf(transaction -> transaction.getUuid().equals(transactionEntity.getUuid()));
        transactions.add(transactionEntity);
        return transactionEntity;
    }

    @Override
    public Optional<TransactionEntity> find(String uuid) {
        return transactions.stream()
                .filter(t -> t.getUuid().equals(uuid))
                .findFirst();
    }
}
