package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionUpdater;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TransactionUpdaterImpl implements TransactionUpdater {

    private final TransactionIdentity account;
    @Override
    public TransactionIdentity update() {
        return account;
    }
}
