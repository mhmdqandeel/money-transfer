package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity;

import com.progressoft.aiva.induction.money.transfer.core.shared.identity.Identity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

public interface RevertedTransactionIdentity extends Identity {

    String getReason();

    TransactionIdentity getTransactionIdentity();
}
