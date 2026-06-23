package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.entity.RevertedTransaction;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.Transaction;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.time.Instant;
import java.util.UUID;

public class RevertedTransactionCreatorImpl implements RevertedTransactionCreator {

    private String reason;
    private Transaction transactionIdentity;

    @Override
    public RevertedTransactionCreator reason(String reason) {
        this.reason = reason;
        return this;
    }

    @Override
    public RevertedTransactionCreator transactionIdentity(TransactionIdentity transactionIdentity) {
        this.transactionIdentity = (Transaction) transactionIdentity;
        return this;
    }

    @Override
    public RevertedTransactionIdentity create() {
        return new RevertedTransaction(
                UUID.randomUUID().toString(),
                Instant.now(),
                transactionIdentity,
                reason
        );
    }
}
