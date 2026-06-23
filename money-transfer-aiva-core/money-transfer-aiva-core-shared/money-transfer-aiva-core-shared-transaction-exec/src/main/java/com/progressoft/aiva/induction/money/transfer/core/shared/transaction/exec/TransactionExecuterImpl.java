package com.progressoft.aiva.induction.money.transfer.core.shared.transaction.exec;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import lombok.AllArgsConstructor;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.function.Supplier;

@AllArgsConstructor
public class TransactionExecuterImpl implements TransactionExecuter {

    private final TransactionTemplate transactionTemplate;

    @Override
    public <T> T execute(Supplier<T> supplier) {
        return transactionTemplate.execute(status -> {
            try {
                return supplier.get();
            } catch (RuntimeException exception) {
                status.setRollbackOnly();
                throw exception;
            }
        });
    }

    @Override
    public void executeWithoutResult(Runnable runnable) {
        transactionTemplate.execute(status -> {
            try {
                runnable.run();
            } catch (Exception e) {
                status.setRollbackOnly();
                throw e;
            }
            return null;
        });
    }
}