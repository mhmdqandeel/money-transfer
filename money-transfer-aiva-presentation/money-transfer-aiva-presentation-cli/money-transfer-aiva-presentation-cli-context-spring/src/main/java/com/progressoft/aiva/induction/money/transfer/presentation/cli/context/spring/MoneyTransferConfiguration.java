package com.progressoft.aiva.induction.money.transfer.presentation.cli.context.spring;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.AccountUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.function.impl.CsvAccountLoader;
import com.progressoft.aiva.induction.money.transfer.core.account.function.impl.SpringCsvAccountLoader;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ServerInternalError;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.presentation.cli.app.CLIApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ResourceLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
public class MoneyTransferConfiguration {

    @Autowired
    private ResourceLoader resourceLoader;

    @Autowired
    private void initializeAccounts(AccountDao accountDao) {
        try {

            String contentAsString = resourceLoader.getResource("classpath:accounts.csv")
                    .getContentAsString(StandardCharsets.UTF_8);

            SpringCsvAccountLoader loader = new SpringCsvAccountLoader(contentAsString, accountDao);
            loader.load();

        } catch (IOException e) {
            System.out.println("Error is:" + e.getMessage());
            throw new ServerInternalError(DefaultErrorMessage.of("", e.getMessage()));
        }
    }

    @Bean
    public CLIApp cliApp(AccountUseCaseFactory accountUseCaseFactory, TransactionUseCaseFactory transactionUseCaseFactory) {
        return new CLIApp(accountUseCaseFactory, transactionUseCaseFactory);
    }
}