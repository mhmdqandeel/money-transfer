package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class InMemoryRevertedTransactionDao implements RevertedTransactionDao {

    private final List<RevertedTransactionIdentity> revertedTransactions;

    public InMemoryRevertedTransactionDao(List<RevertedTransactionIdentity> revertedTransactions) {
        this.revertedTransactions = revertedTransactions;
    }

    @Override
    public RevertedTransactionIdentity save(RevertedTransactionIdentity entity) {
        revertedTransactions.removeIf(revertedTransaction -> revertedTransaction.getUuid().equals(entity.getUuid()));
        revertedTransactions.add(entity);
        return entity;
    }

    @Override
    public Optional<RevertedTransactionIdentity> find(String uuid) {
        return revertedTransactions.stream()
                .filter(t -> t.getUuid().equals(uuid))
                .findFirst();
    }

    @Override
    public List<RevertedTransactionIdentity> findAll() {
        return Collections.unmodifiableList(revertedTransactions);
    }

    @Override
    public RevertedTransactionCreator creator() {
        return new RevertedTransactionCreatorImpl();
    }

    @Override
    public boolean isExists(String uuid) {
        return revertedTransactions.stream()
                .anyMatch(revertedTransaction -> revertedTransaction.getTransactionIdentity().getUuid().equals(uuid));
    }
}
