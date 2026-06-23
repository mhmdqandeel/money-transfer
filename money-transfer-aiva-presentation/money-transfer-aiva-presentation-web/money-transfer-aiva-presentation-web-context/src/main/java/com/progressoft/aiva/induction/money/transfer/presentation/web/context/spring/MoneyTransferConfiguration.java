package com.progressoft.aiva.induction.money.transfer.presentation.web.context.spring;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.function.impl.RestCsvAccountLoader;
import com.progressoft.aiva.induction.money.transfer.core.account.function.impl.dto.AccountLoaderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class MoneyTransferConfiguration {

    @Autowired
    public void initializeAccounts(
            AccountDao accountDao,
            RestClient restClient,
            @Value("${account-loader.base-url}") String baseUrl) {

        AccountLoaderResponse response =
                restClient.get()
                        .uri(baseUrl)
                        .retrieve()
                        .body(AccountLoaderResponse.class);

        RestCsvAccountLoader restCsvAccountLoader = new RestCsvAccountLoader(accountDao, response);

        restCsvAccountLoader.load();
    }
}