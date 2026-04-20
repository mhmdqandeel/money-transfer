package com.progressoft.aiva.induction.money.transfer.account.factory;

import com.progressoft.aiva.induction.money.transfer.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.shared.usecase.SupplierUseCase;

import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:47, Monday, 4/20/26**
 */
public interface AccountUseCaseFactory {
    SupplierUseCase<List<AccountEntityDto>> listAccountUseCase();
}
