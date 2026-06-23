package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.entity.RevertedTransaction;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;

import java.util.List;
import java.util.function.Function;

public class JpaRevertedTransactionDao implements RevertedTransactionDao {

    private final RevertedTransactionRepository repository;

    public JpaRevertedTransactionDao(RevertedTransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public RevertedTransactionIdentity save(RevertedTransactionIdentity entity) {
        return repository.save((RevertedTransaction) entity);
    }

    @Override
    public java.util.Optional<RevertedTransactionIdentity> find(String uuid) {
        return repository.findById(uuid)
                .map(Function.identity());
    }

    @Override
    public List<RevertedTransactionIdentity> findAll() {
        return List.copyOf(repository.findAll());

    }

    @Override
    public RevertedTransactionCreator creator() {
        return new RevertedTransactionCreatorImpl();
    }

    @Override
    public boolean isExists(String uuid) {
        return repository.existsById(uuid);
    }

}
