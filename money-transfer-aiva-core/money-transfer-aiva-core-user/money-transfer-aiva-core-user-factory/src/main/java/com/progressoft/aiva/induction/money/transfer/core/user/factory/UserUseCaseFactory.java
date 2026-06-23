package com.progressoft.aiva.induction.money.transfer.core.user.factory;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LoginRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LogoutRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.response.LoginResponse;

public interface UserUseCaseFactory {

    FunctionalUseCase<LoginRequest, LoginResponse> loginUseCase();
    ConsumerUseCase<LogoutRequest> logoutUseCase();
}
