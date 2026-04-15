package com.progressoft.aiva.induction.money.transfer.account.usecase;

import com.progressoft.aiva.induction.money.transfer.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.account.usecase.dto.AccountEntityDto;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ListAccountUseCase {
    private final AccountDao accountDao;

    public List<AccountEntityDto> listAccounts() {
        return accountDao.findAll()
                .stream()
                .map(entity -> new AccountEntityDto(
                        entity.getAccountNumber(),
                        entity.getBalance(),
                        entity.getCurrency())
                ).toList();
    }
}
