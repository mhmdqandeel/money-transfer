package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DepositRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import lombok.RequiredArgsConstructor;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
@RequiredArgsConstructor
public class FakeAccountUseCaseDomainFactory implements AccountUseCaseDomainFactory {

    private final FunctionalUseCase<String, AccountIdentity> findAccountByAccountNumberUseCase;
    private final FunctionalUseCase<DeductAmountRequest, AccountIdentity> deductFromAccountUseCase;
    private final FunctionalUseCase<DepositRequest, AccountIdentity> depositAmountUseCase;

    @Override
    public FunctionalUseCase<String, AccountIdentity> findAccountByAccountNumberUseCase() {
        return findAccountByAccountNumberUseCase;
    }

    @Override
    public FunctionalUseCase<DeductAmountRequest, AccountIdentity> deductAmountUseCase() {
        return deductFromAccountUseCase;
    }

    @Override
    public FunctionalUseCase<DepositRequest, AccountIdentity> depositAmountUseCase() {
        return depositAmountUseCase;
    }
}
