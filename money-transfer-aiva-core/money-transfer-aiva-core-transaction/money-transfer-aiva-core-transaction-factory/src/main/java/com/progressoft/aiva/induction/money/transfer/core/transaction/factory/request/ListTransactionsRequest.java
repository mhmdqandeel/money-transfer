package com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request;

import java.time.Instant;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:06, Sunday, 4/26/26**
 */
public record ListTransactionsRequest(
        Instant createdFrom,
        Instant createdTo
) {
}
