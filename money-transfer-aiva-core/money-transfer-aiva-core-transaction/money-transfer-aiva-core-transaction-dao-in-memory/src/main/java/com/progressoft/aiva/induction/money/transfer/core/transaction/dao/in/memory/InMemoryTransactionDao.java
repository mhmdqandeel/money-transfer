package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Direction;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionUpdater;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.time.Instant;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class InMemoryTransactionDao implements TransactionDao {
    // CRUD IMPL
    private final List<TransactionIdentity> transactions;

    public InMemoryTransactionDao(List<TransactionIdentity> transactions) {
        this.transactions = transactions;
    }

    @Override
    public TransactionIdentity save(TransactionIdentity transactionEntity) {
        transactions.removeIf(transaction -> transaction.getUuid().equals(transactionEntity.getUuid()));
        transactions.add(transactionEntity);
        return transactionEntity;
    }

    @Override
    public Optional<TransactionIdentity> find(String uuid) {
        return transactions.stream()
                .filter(t -> t.getUuid().equals(uuid))
                .findFirst();
    }

    @Override
    public List<TransactionIdentity> findAll() {
        return Collections.unmodifiableList(transactions);
    }

    @Override
    public TransactionCreator creator() {
        return new TransactionCreatorImpl();
    }

    @Override
    public TransactionUpdater updater(TransactionIdentity identity) {
        return new TransactionUpdaterImpl(identity);
    }

    @Override
    public Paged<TransactionIdentity> findAll(Page page, Instant createdFrom, Instant createdTo) {
        Stream<TransactionIdentity> stream = transactions.stream();

        if (page.direction().equals(Direction.DESC)) {
            stream = stream.sorted(Comparator.comparing(TransactionIdentity::getCreatedAt).reversed());
        } else {
            stream = stream.sorted(Comparator.comparing(TransactionIdentity::getCreatedAt));
        }

        List<TransactionIdentity> allFilteredElements = stream.filter(transactionEntity ->
                        !transactionEntity.getCreatedAt().isBefore(createdFrom)
                                && !transactionEntity.getCreatedAt().isAfter(createdTo))
                .toList();

        long totalElements = allFilteredElements.size();

        List<TransactionIdentity> content = allFilteredElements.stream()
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
