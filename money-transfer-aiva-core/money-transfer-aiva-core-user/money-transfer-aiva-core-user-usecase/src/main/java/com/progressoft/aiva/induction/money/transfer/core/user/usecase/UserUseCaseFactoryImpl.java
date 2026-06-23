package com.progressoft.aiva.induction.money.transfer.core.user.usecase;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.user.dao.UserDao;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.UserUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LoginRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LogoutRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.response.LoginResponse;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.UserTokenUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.usecase.mian.LoginUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.usecase.mian.LogoutUseCase;

public class UserUseCaseFactoryImpl implements UserUseCaseFactory {

    private final LoginUseCase loginUseCase;
    private final LogoutUseCase logoutUseCase;

    public UserUseCaseFactoryImpl(UserDao userDao, UserTokenUseCaseDomainFactory useCaseDomainFactory, TransactionExecuter transactionExecuter) {
        this.loginUseCase = new LoginUseCase(userDao, useCaseDomainFactory);
        this.logoutUseCase = new LogoutUseCase(useCaseDomainFactory, transactionExecuter);
    }

    @Override
    public FunctionalUseCase<LoginRequest, LoginResponse> loginUseCase() {
        return loginUseCase;
    }

    @Override
    public ConsumerUseCase<LogoutRequest> logoutUseCase() {
        return logoutUseCase;
    }
}
