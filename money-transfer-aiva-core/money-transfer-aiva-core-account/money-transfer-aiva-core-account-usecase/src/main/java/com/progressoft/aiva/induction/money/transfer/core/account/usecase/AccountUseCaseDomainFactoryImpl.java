package com.progressoft.aiva.induction.money.transfer.core.account.usecase;


import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DepositRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain.DeductAmountUseCase;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain.DepositUseCase;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain.FindAccountByAccountNumberUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;

public class AccountUseCaseDomainFactoryImpl implements AccountUseCaseDomainFactory {

    private final FindAccountByAccountNumberUseCase findAccountByAccountNumberUseCase;
    private final DeductAmountUseCase deductAmountUseCase;
    private final DepositUseCase depositAmountUseCase;

    public AccountUseCaseDomainFactoryImpl(AccountDao accountDao) {
        findAccountByAccountNumberUseCase = new FindAccountByAccountNumberUseCase(accountDao);
        deductAmountUseCase = new DeductAmountUseCase(accountDao);
        depositAmountUseCase = new DepositUseCase(accountDao);
    }

    @Override
    public FunctionalUseCase<String, AccountIdentity> findAccountByAccountNumberUseCase() {
        return findAccountByAccountNumberUseCase;
    }

    @Override
    public FunctionalUseCase<DeductAmountRequest, AccountIdentity> deductAmountUseCase() {
        return deductAmountUseCase;
    }

    @Override
    public FunctionalUseCase<DepositRequest, AccountIdentity> depositAmountUseCase() {
        return depositAmountUseCase;
    }
}
