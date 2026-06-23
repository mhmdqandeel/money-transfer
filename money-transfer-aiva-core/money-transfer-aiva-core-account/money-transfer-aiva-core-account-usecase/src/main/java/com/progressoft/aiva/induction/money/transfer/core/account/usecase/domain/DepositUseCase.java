package com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DepositRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class DepositUseCase implements FunctionalUseCase<DepositRequest, AccountIdentity> {

    private final AccountDao accountDao;

    @Override
    public AccountIdentity execute(DepositRequest request) {
        AccountIdentity oldAccount = request.account();

        BigDecimal newBalance = oldAccount.getBalance().add(request.amount());

        AccountIdentity updatedAccount = accountDao.updater(oldAccount)
                .balance(newBalance)
                .update();

        return accountDao.save(updatedAccount);
    }
}
