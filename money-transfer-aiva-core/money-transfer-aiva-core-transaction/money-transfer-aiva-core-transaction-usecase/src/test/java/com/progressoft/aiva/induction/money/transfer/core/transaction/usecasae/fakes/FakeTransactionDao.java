package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes;

import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
@Getter
@RequiredArgsConstructor
public class FakeTransactionDao implements TransactionDao {

    private final List<TransactionEntity> transactions;

    private int saveCounter = 0;

    private int findAllWithPageAndFilterCounter = 0;

    private Instant createdFrom;
    private Instant createdTo;

    @Override
    public TransactionEntity save(TransactionEntity transactionEntity) {
        saveCounter++;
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
        return List.of();
    }


    @Override
    public Paged<TransactionEntity> findAll(Page page, Instant createdFrom, Instant createdTo) {
        findAllWithPageAndFilterCounter++;

        this.createdFrom = createdFrom;
        this.createdTo = createdTo;

        List<TransactionEntity> filtered = transactions.stream()
                .filter(t -> Optional.ofNullable(createdFrom)
                        .map(from -> t.getCreatedAt().compareTo(from) >= 0)
                        .orElse(true))
                .filter(t -> Optional.ofNullable(createdTo)
                        .map(to -> t.getCreatedAt().compareTo(to) <= 0)
                        .orElse(true))
                .toList();

        long totalElements = filtered.size();

        int size = page.size();
        int pageNo = page.page();
        List<TransactionEntity> content = filtered.stream()
                .skip((long) pageNo * size)
                .limit(size)
                .toList();

        int totalPages = size == 0
                ? 0
                : (int) Math.ceil((double) totalElements / size);

        Paged.PageData pageData = new Paged.PageData(pageNo, size, totalElements, totalPages);
        return new Paged<>(content, pageData);
    }
}
