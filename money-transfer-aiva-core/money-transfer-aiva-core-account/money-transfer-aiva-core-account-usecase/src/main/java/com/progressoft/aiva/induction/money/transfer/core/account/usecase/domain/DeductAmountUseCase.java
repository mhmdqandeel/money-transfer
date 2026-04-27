package com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.errors.AccountErrors;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.NotAcceptableException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:50, Sunday, 4/26/26**
 */
@AllArgsConstructor
public class DeductAmountUseCase implements FunctionalUseCase<DeductAmountRequest, AccountIdentity> {

    private final AccountDao accountDao;

    @Override
    public AccountIdentity execute(DeductAmountRequest request) {
        AccountIdentity oldAccount = request.account();
        if (oldAccount.getBalance().compareTo(request.amount()) < 0) {
            throw new NotAcceptableException(AccountErrors.INSUFFICIENT_FUNDS);
        }

        BigDecimal newBalance = oldAccount.getBalance().subtract(request.amount());

        AccountIdentity updatedAccount = accountDao.updater(oldAccount)
                .balance(newBalance)
                .update();

        return accountDao.save(updatedAccount);
    }
}
