package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.port;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.jpa.JpaRevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.jpa.RevertedTransactionRepository;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.RevertedTransactionUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.RevertedTransactionUseCaseDomainFactoryImpl;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages = "com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.entity")
@EnableJpaRepositories(basePackages = "com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.jpa")
public class RevertedTransactionConfiguration {

    @Bean
    public RevertedTransactionDao revertedTransactionDao(RevertedTransactionRepository transactionRepository) {
        return new JpaRevertedTransactionDao(transactionRepository);
    }

    @Bean
    public RevertedTransactionUseCaseDomainFactory revertedTransactionUseCaseDomainFactory(RevertedTransactionDao revertedTransactionDao,
                                                                                           AccountUseCaseDomainFactory accountUseCaseDomainFactory) {
        return new RevertedTransactionUseCaseDomainFactoryImpl(revertedTransactionDao, accountUseCaseDomainFactory);
    }
}
