package com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.errors.AccountErrors;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.NotAcceptableException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FindAccountByAccountNumberUseCase implements FunctionalUseCase<String, AccountIdentity> {
    private final AccountDao dao;

    @Override
    public AccountIdentity execute(String accountNumber) {
        return dao.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new NotAcceptableException(AccountErrors.ACCOUNT_NOT_FOUND));
    }
}
