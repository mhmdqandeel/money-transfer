package com.progressoft.aiva.induction.money.transfer.core.account.factory;


import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.SupplierUseCase;

import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:47, Monday, 4/20/26**
 */
public interface AccountUseCaseFactory {
    SupplierUseCase<List<AccountEntityDto>> listAccountUseCase();
}
