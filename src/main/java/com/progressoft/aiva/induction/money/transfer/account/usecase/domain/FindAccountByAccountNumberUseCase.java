package com.progressoft.aiva.induction.money.transfer.account.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.account.errors.AccountErrors;
import com.progressoft.aiva.induction.money.transfer.shared.exception.NotAcceptableException;
import com.progressoft.aiva.induction.money.transfer.shared.usecase.FunctionalUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FindAccountByAccountNumberUseCase implements FunctionalUseCase<String, AccountEntity> {
    private final AccountDao dao;

    @Override
    public AccountEntity execute(String accountNumber) {
        return dao.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new NotAcceptableException(AccountErrors.ACCOUNT_NOT_FOUND));
    }
}
