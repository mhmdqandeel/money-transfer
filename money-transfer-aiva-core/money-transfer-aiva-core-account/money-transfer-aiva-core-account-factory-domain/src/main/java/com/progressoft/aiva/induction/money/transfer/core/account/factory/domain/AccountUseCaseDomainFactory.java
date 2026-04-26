package com.progressoft.aiva.induction.money.transfer.core.account.factory.domain;


import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:47, Monday, 4/20/26**
 */
public interface AccountUseCaseDomainFactory {
    FunctionalUseCase<String, AccountEntity> findAccountByAccountNumberUseCase();
    FunctionalUseCase<DeductAmountRequest, AccountEntity> deductAmountUseCase();
}
