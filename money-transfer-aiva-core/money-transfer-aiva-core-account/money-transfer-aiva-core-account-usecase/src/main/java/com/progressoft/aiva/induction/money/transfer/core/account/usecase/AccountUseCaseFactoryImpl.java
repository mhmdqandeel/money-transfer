package com.progressoft.aiva.induction.money.transfer.core.account.usecase;


import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.AccountUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.main.ListAccountUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.SupplierUseCase;

import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:09, Monday, 4/20/26**
 */
public class AccountUseCaseFactoryImpl implements AccountUseCaseFactory {

    private final ListAccountUseCase listAccountUseCase;

    public AccountUseCaseFactoryImpl(AccountDao accountDao) {
        listAccountUseCase = new ListAccountUseCase(accountDao);
    }

    @Override
    public SupplierUseCase<List<AccountEntityDto>> listAccountUseCase() {
        return listAccountUseCase;
    }
}
