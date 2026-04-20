package com.progressoft.aiva.induction.money.transfer.account.factory;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.shared.usecase.FunctionalUseCase;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:47, Monday, 4/20/26**
 */
public interface AccountUseCaseDomainFactory {
    FunctionalUseCase<String, AccountEntity> findAccountByAccountNumberUseCase();
}
