package com.progressoft.aiva.induction.money.transfer;

import com.progressoft.aiva.induction.money.transfer.core.shared.transaction.exec.TransactionExecuterImpl;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.support.TransactionTemplate;

@Configuration
public class SharedConfiguration {

    @Bean
    public TransactionExecuter transactionExecuter(TransactionTemplate transactionTemplate) {
        return new TransactionExecuterImpl(transactionTemplate);
    }
}