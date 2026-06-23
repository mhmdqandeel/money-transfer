package com.progressoft.aiva.induction.money.transfer.core.account.config;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.jpa.AccountRepository;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.jpa.JpaAccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.AccountUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.AccountUseCaseDomainFactoryImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.AccountUseCaseFactoryImpl;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages = "com.progressoft.aiva.induction.money.transfer.core.account.entity")
@EnableJpaRepositories(basePackages = "com.progressoft.aiva.induction.money.transfer.core.account.dao.jpa")
public class AccountConfiguration {

    @Bean
    public AccountDao accountDao(AccountRepository accountRepository) {
        return new JpaAccountDao(accountRepository);
    }

    @Bean
    public AccountUseCaseFactory accountUseCaseFactory(AccountDao accountDao) {
        return new AccountUseCaseFactoryImpl(accountDao);
    }

    @Bean
    public AccountUseCaseDomainFactory useCaseDomainFactory(AccountDao accountDao) {
        return new AccountUseCaseDomainFactoryImpl(accountDao);
    }
}