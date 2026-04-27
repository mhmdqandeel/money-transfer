package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import lombok.RequiredArgsConstructor;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
@RequiredArgsConstructor
public class FakeAccountUseCaseDomainFactory implements AccountUseCaseDomainFactory {

    private final FunctionalUseCase<String, AccountEntity> findAccountByAccountNumberUseCase;
    private final FunctionalUseCase<DeductAmountRequest, AccountEntity> deductFromAccountUseCase;

    @Override
    public FunctionalUseCase<String, AccountEntity> findAccountByAccountNumberUseCase() {
        return findAccountByAccountNumberUseCase;
    }

    @Override
    public FunctionalUseCase<DeductAmountRequest, AccountEntity> deductAmountUseCase() {
        return deductFromAccountUseCase;
    }
}
