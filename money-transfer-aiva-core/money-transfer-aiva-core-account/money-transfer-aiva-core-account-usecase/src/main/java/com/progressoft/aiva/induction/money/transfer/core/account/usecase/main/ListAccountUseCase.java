package com.progressoft.aiva.induction.money.transfer.core.account.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.SupplierUseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ListAccountUseCase implements SupplierUseCase<List<AccountEntityDto>> {
    private final AccountDao accountDao;

    @Override
    public List<AccountEntityDto> execute() {
        return accountDao.findAll()
                .stream()
                .map(entity -> new AccountEntityDto(
                        entity.getAccountNumber(),
                        entity.getBalance(),
                        entity.getCurrency())
                ).toList();
    }
}
