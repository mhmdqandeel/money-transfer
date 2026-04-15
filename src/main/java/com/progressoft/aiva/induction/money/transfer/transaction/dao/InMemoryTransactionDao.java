package com.progressoft.aiva.induction.money.transfer.transaction.dao;


import com.progressoft.aiva.induction.money.transfer.transaction.entity.TransactionEntity;

import java.util.List;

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
}
