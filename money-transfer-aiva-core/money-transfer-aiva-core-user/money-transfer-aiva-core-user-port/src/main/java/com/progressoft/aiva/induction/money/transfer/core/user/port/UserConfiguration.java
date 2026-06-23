package com.progressoft.aiva.induction.money.transfer.core.user.port;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.user.dao.UserDao;
import com.progressoft.aiva.induction.money.transfer.core.user.dao.jpa.JpaUserDao;
import com.progressoft.aiva.induction.money.transfer.core.user.dao.jpa.UserRepository;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.UserUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.UserTokenUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.usecase.UserUseCaseFactoryImpl;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages = "com.progressoft.aiva.induction.money.transfer.core.user.entity")
@EnableJpaRepositories(basePackages = "com.progressoft.aiva.induction.money.transfer.core.user.dao.jpa")
@ComponentScan(basePackages = "com.progressoft.aiva.induction.money.transfer")
public class UserConfiguration {

    @Bean
    public UserDao userDao(UserRepository userRepository) {
        return new JpaUserDao(userRepository);
    }

    @Bean
    public UserUseCaseFactory userUseCaseFactory(UserDao userDao,
                                                 UserTokenUseCaseDomainFactory userTokenUseCaseDomainFactory,
                                                 TransactionExecuter transactionExecuter) {
        return new UserUseCaseFactoryImpl(userDao, userTokenUseCaseDomainFactory, transactionExecuter);
    }
}
