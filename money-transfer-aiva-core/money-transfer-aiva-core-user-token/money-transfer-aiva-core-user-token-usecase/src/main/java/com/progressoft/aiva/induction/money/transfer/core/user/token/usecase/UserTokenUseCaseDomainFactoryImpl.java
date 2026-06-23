package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.UserTokenUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.request.DenyAllTokensRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenGenerator;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.dto.TokenPayload;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.domain.DenyAllTokensUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.domain.GenerateTokenUseCase;

public class UserTokenUseCaseDomainFactoryImpl implements UserTokenUseCaseDomainFactory {

    private final GenerateTokenUseCase generateTokenUseCase;
    private final DenyAllTokensUseCase denyAllTokensUseCase;

    public UserTokenUseCaseDomainFactoryImpl(UserTokenDao userTokenDao,
                                             long tokenExpirationTime,
                                             int numberOfTokensToKeep,
                                             TransactionExecuter transactionExecuter,
                                             TokenGenerator tokenGenerator) {
        this.generateTokenUseCase = new GenerateTokenUseCase(userTokenDao,
                tokenExpirationTime,
                numberOfTokensToKeep,
                transactionExecuter,
                tokenGenerator);
        this.denyAllTokensUseCase = new DenyAllTokensUseCase(userTokenDao);
    }

    @Override
    public FunctionalUseCase<UserIdentity, String> generateTokenUseCase() {
        return generateTokenUseCase;
    }

    @Override
    public ConsumerUseCase<DenyAllTokensRequest> denyAllTokensUseCase() {
        return denyAllTokensUseCase;
    }
}
