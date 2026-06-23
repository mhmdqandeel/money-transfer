package com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.request.DenyAllTokensRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;

public interface UserTokenUseCaseDomainFactory {

    FunctionalUseCase<UserIdentity, String> generateTokenUseCase();
    ConsumerUseCase<DenyAllTokensRequest> denyAllTokensUseCase();
}
