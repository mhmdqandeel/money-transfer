package com.progressoft.aiva.induction.money.transfer.account.usecase;

import com.progressoft.aiva.induction.money.transfer.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.account.errors.AccountErrors;
import com.progressoft.aiva.induction.money.transfer.shared.exception.NotAcceptableException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FindAccountUseCase {
    private final AccountDao dao;

    public AccountEntity findAccountByAccountNumber(String accountNumber) {
        AccountEntity accountEntity = dao.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new NotAcceptableException(AccountErrors.ACCOUNT_NOT_FOUND));

        return accountEntity;
    }


}
