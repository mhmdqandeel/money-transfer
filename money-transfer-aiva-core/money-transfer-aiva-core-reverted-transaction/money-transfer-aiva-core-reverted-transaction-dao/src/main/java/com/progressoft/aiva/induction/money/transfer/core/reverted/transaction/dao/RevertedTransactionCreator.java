package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Creator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

public interface RevertedTransactionCreator extends Creator<RevertedTransactionIdentity> {
    RevertedTransactionCreator reason(String reason);
    RevertedTransactionCreator transactionIdentity(TransactionIdentity transactionIdentity);
    RevertedTransactionIdentity create();
}
