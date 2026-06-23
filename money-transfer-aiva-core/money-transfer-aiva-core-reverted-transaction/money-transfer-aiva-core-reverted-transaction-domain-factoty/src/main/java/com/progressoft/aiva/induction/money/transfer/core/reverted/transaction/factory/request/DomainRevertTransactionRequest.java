package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request;

import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

public record DomainRevertTransactionRequest(TransactionIdentity transaction, String reason) {
}
