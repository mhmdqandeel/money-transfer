package com.progressoft.aiva.induction.money.transfer.core.user.token.factory;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.request.ValidateTokenRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.request.ValidateUserRoleRequest;

public interface UserTokenUseCaseFactory {
    ConsumerUseCase<String> validateTokenUseCase();
    ConsumerUseCase<ValidateUserRoleRequest> validateUserRoleUseCase();
}
