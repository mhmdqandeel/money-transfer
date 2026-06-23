package com.progressoft.aiva.induction.money.transfer.presentation.web.context.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfiguration {

    @Bean
    public RestClient accountLoaderRestClient() {
        return RestClient.create();
    }
}
