package com.progressoft.aiva.induction.money.transfer.core.account.factory;


import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.SupplierUseCase;

import java.util.List;

public interface AccountUseCaseFactory {
    SupplierUseCase<List<AccountEntityDto>> listAccountUseCase();
}
