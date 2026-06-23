package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Direction;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionUpdater;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.Transaction;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@AllArgsConstructor
public class JpaTransactionDao implements TransactionDao {

    private final TransactionRepository transactionRepository;

    @Override
    public Paged<TransactionIdentity> findAll(Page page, Instant createdFrom, Instant createdTo) {

        PageRequest pageRequest = PageRequest.of(
                page.page(),
                page.size(),
                Sort.by(
                        page.direction() == Direction.ASC
                                ? Sort.Direction.ASC
                                : Sort.Direction.DESC,
                        "createdAt"
                )
        );

        org.springframework.data.domain.Page<TransactionIdentity> result =
                transactionRepository.findAllByCreatedAtBetween(createdFrom, createdTo, pageRequest);

        return new Paged<>(
                result.getContent(),
                new Paged.PageData(
                        result.getNumber(),
                        result.getSize(),
                        result.getTotalElements(),
                        result.getTotalPages()
                )
        );
    }
//
//    public org.springframework.data.domain.Page<TransactionIdentity> findAll(Pageable page, Instant createdFrom, Instant createdTo) {
//
//        return transactionRepository.findAll(createdFrom, createdTo, page);
//    }

    @Override
    public TransactionIdentity save(TransactionIdentity entity) {
        return transactionRepository.save((Transaction) entity);
    }

    @Override
    public Optional<TransactionIdentity> find(String uuid) {
        return transactionRepository.findById(uuid)
                .map(Function.identity());
    }

    @Override
    public List<TransactionIdentity> findAll() {
        return List.copyOf(transactionRepository.findAll());
    }

    @Override
    public TransactionCreator creator() {
        return new TransactionCreatorImpl();
    }

    @Override
    public TransactionUpdater updater(TransactionIdentity identity) {
        return new TransactionUpdaterImpl(identity);
    }
}
