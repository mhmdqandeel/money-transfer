package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.entity.RevertedTransaction;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.Transaction;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.time.Instant;
import java.util.UUID;

public class RevertedTransactionCreatorImpl implements RevertedTransactionCreator {

    private String reason;
    private TransactionIdentity transactionIdentity;

    @Override
    public RevertedTransactionCreator reason(String reason) {
        this.reason = reason;
        return this;
    }

    @Override
    public RevertedTransactionCreator transactionIdentity(TransactionIdentity transactionIdentity) {
        this.transactionIdentity = transactionIdentity;
        return this;
    }

    @Override
    public RevertedTransactionIdentity create() {
        return new RevertedTransaction(
                UUID.randomUUID().toString(),
                Instant.now(),
                (Transaction) transactionIdentity,
                reason
        );
    }
}