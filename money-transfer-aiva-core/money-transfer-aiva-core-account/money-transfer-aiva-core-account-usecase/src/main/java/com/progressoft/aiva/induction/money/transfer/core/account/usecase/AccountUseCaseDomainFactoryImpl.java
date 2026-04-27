package com.progressoft.aiva.induction.money.transfer.core.account.usecase;


import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain.DeductAmountUseCase;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain.FindAccountByAccountNumberUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:50, Monday, 4/20/26**
 */
public class AccountUseCaseDomainFactoryImpl implements AccountUseCaseDomainFactory {

    private final FindAccountByAccountNumberUseCase findAccountByAccountNumberUseCase;
    private final DeductAmountUseCase deductAmountUseCase;

    public AccountUseCaseDomainFactoryImpl(AccountDao accountDao) {
        findAccountByAccountNumberUseCase = new FindAccountByAccountNumberUseCase(accountDao);
        deductAmountUseCase = new DeductAmountUseCase(accountDao);
    }

    @Override
    public FunctionalUseCase<String, AccountIdentity> findAccountByAccountNumberUseCase() {
        return findAccountByAccountNumberUseCase;
    }

    @Override
    public FunctionalUseCase<DeductAmountRequest, AccountIdentity> deductAmountUseCase() {
        return deductAmountUseCase;
    }
}
