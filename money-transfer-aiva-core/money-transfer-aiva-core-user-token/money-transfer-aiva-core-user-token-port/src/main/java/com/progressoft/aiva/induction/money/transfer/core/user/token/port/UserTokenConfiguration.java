package com.progressoft.aiva.induction.money.transfer.core.user.token.port;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.jpa.JpaUserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.jpa.UserTokenRepository;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.UserTokenUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.UserTokenUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenGenerator;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenVerifier;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.impl.TokenGeneratorImpl;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.impl.TokenVerifierImpl;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.UserTokenUseCaseDomainFactoryImpl;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.UserTokenUseCaseFactoryImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages = "com.progressoft.aiva.induction.money.transfer.core.user.token.entity")
@EnableJpaRepositories(basePackages = "com.progressoft.aiva.induction.money.transfer.core.user.token.dao.jpa")
public class UserTokenConfiguration {

    @Bean
    public UserTokenDao userTokenDao(UserTokenRepository userTokenRepository) {
        return new JpaUserTokenDao(userTokenRepository);
    }

    @Bean
    public TokenGenerator tokenGenerator(@Value("${jwt.secret}") String secret){
        return new TokenGeneratorImpl(secret);
    }

    @Bean
    public TokenVerifier tokenVerifier(@Value("${jwt.secret}") String secret){
        return new TokenVerifierImpl(secret);
    }

    @Bean
    public UserTokenUseCaseDomainFactory userTokenUseCaseDomainFactory(UserTokenDao userTokenDao,
                                                                       @Value("${token.expiration.minutes}") long tokenExpiration,
                                                                       @Value("${token.number.of.tokens.to.keep}") int numberOfTokensToKeep,
                                                                       TransactionExecuter transactionExecuter,
                                                                       TokenGenerator tokenGenerator) {
        return new UserTokenUseCaseDomainFactoryImpl(userTokenDao, tokenExpiration, numberOfTokensToKeep, transactionExecuter, tokenGenerator);
    }

    @Bean
    public UserTokenUseCaseFactory userTokenUseCaseFactory(UserTokenDao userTokenDao, TokenVerifier tokenVerifier) {
        return new UserTokenUseCaseFactoryImpl(userTokenDao, tokenVerifier);
    }
}
