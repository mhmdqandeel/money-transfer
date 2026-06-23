package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request;

import java.time.Instant;

public record ListTransactionsRequest(
        Instant createdFrom,
        Instant createdTo
) {
}
