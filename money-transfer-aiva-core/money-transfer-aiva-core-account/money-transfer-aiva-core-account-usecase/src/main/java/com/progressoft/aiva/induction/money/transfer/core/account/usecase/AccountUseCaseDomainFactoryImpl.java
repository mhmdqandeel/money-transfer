package com.progressoft.aiva.induction.money.transfer.core.account.usecase;


import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain.DeductAmountUseCaseUseCase;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain.FindAccountByAccountNumberUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:50, Monday, 4/20/26**
 */
public class AccountUseCaseDomainFactoryImpl implements AccountUseCaseDomainFactory {

    private final FindAccountByAccountNumberUseCase findAccountByAccountNumberUseCase;
    private final DeductAmountUseCaseUseCase deductAmountUseCase;

    public AccountUseCaseDomainFactoryImpl(AccountDao accountDao) {
        findAccountByAccountNumberUseCase = new FindAccountByAccountNumberUseCase(accountDao);
        deductAmountUseCase = new DeductAmountUseCaseUseCase(accountDao);
    }

    @Override
    public FunctionalUseCase<String, AccountEntity> findAccountByAccountNumberUseCase() {
        return findAccountByAccountNumberUseCase;
    }

    @Override
    public FunctionalUseCase<DeductAmountRequest, AccountEntity> deductAmountUseCase() {
        return deductAmountUseCase;
    }
}
