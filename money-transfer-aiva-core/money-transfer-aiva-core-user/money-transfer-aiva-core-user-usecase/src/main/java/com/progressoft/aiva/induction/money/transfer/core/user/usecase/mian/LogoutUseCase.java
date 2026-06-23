package com.progressoft.aiva.induction.money.transfer.core.user.usecase.mian;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LogoutRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.UserTokenUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.request.DenyAllTokensRequest;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class LogoutUseCase implements ConsumerUseCase<LogoutRequest> {

    private final UserTokenUseCaseDomainFactory useCaseDomainFactory;
    private final TransactionExecuter transactionExecuter;

    @Override
    public void execute(LogoutRequest request) {
        transactionExecuter.executeWithoutResult(() ->
                useCaseDomainFactory.denyAllTokensUseCase()
                        .execute(new DenyAllTokensRequest(request.uuid()))
        );
    }
}
