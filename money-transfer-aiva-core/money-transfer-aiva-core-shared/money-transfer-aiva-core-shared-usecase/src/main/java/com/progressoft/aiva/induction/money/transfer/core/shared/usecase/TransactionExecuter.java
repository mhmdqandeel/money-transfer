package com.progressoft.aiva.induction.money.transfer.core.shared.usecase;

import java.util.function.Supplier;

public interface TransactionExecuter {
    <T> T execute(Supplier<T> supplier);

    void executeWithoutResult(Runnable runnable);
}
