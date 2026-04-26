package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.in.memory;


import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;

import java.time.Instant;
import java.util.Comparator;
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

    @Override
    public Page<TransactionEntity> findAll(int page, int size, Instant createdFrom, Instant createdTo) {
        List<TransactionEntity> allFilteredElements = transactions.stream()
                .sorted(Comparator.comparing(TransactionEntity::getCreatedAt))
                .filter(transactionEntity -> transactionEntity.getCreatedAt().isAfter(createdFrom)
                        && transactionEntity.getCreatedAt().isBefore(createdTo))
                .toList();


        long totalElements = allFilteredElements.size();

        List<TransactionEntity> content = allFilteredElements.stream()
                .skip((long) page * size)
                .limit(size)
                .toList();
        return new Page<>(content,
                new Page.PageData(
                        page,
                        size,
                        totalElements,
                        Math.toIntExact(Math.ceilDivExact(totalElements, (long) size))
                ));
    }
}
