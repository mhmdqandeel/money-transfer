package com.progressoft.aiva.induction.money.transfer.core.transaction.config;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.RevertedTransactionUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.jpa.JpaTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.jpa.TransactionRepository;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.DefaultAliasBeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.JordanAmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.JordanIbanBeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.JordanMobileNumberBeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.TransactionUseCaseFactoryImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;

@Configuration
@EntityScan(basePackages = "com.progressoft.aiva.induction.money.transfer.core.transaction.entity")
@EnableJpaRepositories(basePackages = "com.progressoft.aiva.induction.money.transfer.core.transaction.dao.jpa")
@ComponentScan(basePackages = "com.progressoft.aiva.induction.money.transfer")
public class TransactionConfiguration {

    @Bean
    public TransactionDao transactionDao(TransactionRepository transactionRepository) {
        return new JpaTransactionDao(transactionRepository);
    }

    @Bean
    public AmountValidator amountValidator() {
        return new JordanAmountValidator();
    }

    @Bean
    public BeneficiaryValidator defaultAliasBeneficiaryValidator(@Value("${min.alias.length}") int min,
                                                                 @Value("${max.alias.length}") int max) {
        return new DefaultAliasBeneficiaryValidator(min, max);
    }

    @Bean
    public BeneficiaryValidator jordanIbanBeneficiaryValidator() {
        return new JordanIbanBeneficiaryValidator();
    }

    @Bean
    public BeneficiaryValidator jordanMobileNumberBeneficiaryValidator() {
        return new JordanMobileNumberBeneficiaryValidator();
    }

    @Bean
    public TransactionUseCaseFactory transactionUseCaseFactory(AmountValidator amountValidator,
                                                               List<BeneficiaryValidator> beneficiaryValidators,
                                                               AccountUseCaseDomainFactory domainFactory,
                                                               TransactionDao dao,
                                                               RevertedTransactionUseCaseDomainFactory revertedTransactionUseCaseDomainFactory,
                                                               TransactionExecuter transactionExecuter) {
        return new TransactionUseCaseFactoryImpl(amountValidator,
                beneficiaryValidators,
                domainFactory,
                dao,
                revertedTransactionUseCaseDomainFactory,
                transactionExecuter
        );
    }
}
