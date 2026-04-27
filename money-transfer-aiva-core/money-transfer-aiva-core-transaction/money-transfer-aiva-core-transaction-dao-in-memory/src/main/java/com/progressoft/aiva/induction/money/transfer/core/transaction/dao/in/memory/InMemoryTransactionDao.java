package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.in.memory;


import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Direction;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;

import java.time.Instant;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class InMemoryTransactionDao implements TransactionDao {
    // CRUD IMPL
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
    public List<TransactionEntity> findAll() {
        return Collections.unmodifiableList(transactions);
    }

    @Override
    public Paged<TransactionEntity> findAll(Page page, Instant createdFrom, Instant createdTo) {
        Stream<TransactionEntity> stream = transactions.stream();

        if (page.direction().equals(Direction.DESC)) {
            stream = stream.sorted(Comparator.comparing(TransactionEntity::getCreatedAt).reversed());
        } else {
            stream = stream.sorted(Comparator.comparing(TransactionEntity::getCreatedAt));
        }

        List<TransactionEntity> allFilteredElements = stream.filter(transactionEntity ->
                        !transactionEntity.getCreatedAt().isBefore(createdFrom)
                                && !transactionEntity.getCreatedAt().isAfter(createdTo))
                .toList();

        long totalElements = allFilteredElements.size();

        List<TransactionEntity> content = allFilteredElements.stream()
                .skip((long) page.page() * page.size())
                .limit(page.size())
                .toList();
        return new Paged<>(content,
                new Paged.PageData(
                        page.page(),
                        page.size(),
                        totalElements,
                        Math.toIntExact(Math.ceilDivExact(totalElements, page.size()))
                ));
    }
}
