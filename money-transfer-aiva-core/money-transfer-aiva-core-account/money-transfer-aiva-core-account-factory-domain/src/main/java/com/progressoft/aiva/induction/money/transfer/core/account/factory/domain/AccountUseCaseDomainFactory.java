package com.progressoft.aiva.induction.money.transfer.core.account.factory.domain;


import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DepositRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;


public interface AccountUseCaseDomainFactory {
    FunctionalUseCase<String, AccountIdentity> findAccountByAccountNumberUseCase();

    FunctionalUseCase<DeductAmountRequest, AccountIdentity> deductAmountUseCase();

    FunctionalUseCase<DepositRequest, AccountIdentity> depositAmountUseCase();

}
