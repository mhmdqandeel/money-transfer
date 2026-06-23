package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.UserTokenUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.request.ValidateTokenRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.request.ValidateUserRoleRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenVerifier;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.main.ValidateTokenUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.main.ValidateUserRoleUseCase;

public class UserTokenUseCaseFactoryImpl implements UserTokenUseCaseFactory {

    private final ValidateTokenUseCase validateTokenUseCase;
    private final ValidateUserRoleUseCase validateUserRoleUseCase;

    public UserTokenUseCaseFactoryImpl(UserTokenDao userTokenDao, TokenVerifier tokenVerifier) {
        this.validateTokenUseCase = new ValidateTokenUseCase(userTokenDao, tokenVerifier);
        this.validateUserRoleUseCase = new ValidateUserRoleUseCase(userTokenDao, tokenVerifier);
    }

    @Override
    public ConsumerUseCase<String> validateTokenUseCase() {
        return validateTokenUseCase;
    }

    @Override
    public ConsumerUseCase<ValidateUserRoleRequest> validateUserRoleUseCase() {
        return validateUserRoleUseCase;
    }
}
