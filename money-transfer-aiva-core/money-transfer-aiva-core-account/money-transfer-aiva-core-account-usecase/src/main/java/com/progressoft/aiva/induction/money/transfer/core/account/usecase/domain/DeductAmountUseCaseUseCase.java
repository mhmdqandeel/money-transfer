package com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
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
public class DeductAmountUseCaseUseCase implements FunctionalUseCase<DeductAmountRequest, AccountEntity> {

    private final AccountDao accountDao;

    @Override
    public AccountEntity execute(DeductAmountRequest request) {
        AccountEntity oldAccount = request.account();
        if (oldAccount.getBalance().compareTo(request.amount()) < 0) {
            throw new NotAcceptableException(AccountErrors.INSUFFICIENT_FUNDS);
        }

        BigDecimal newBalance = oldAccount.getBalance().subtract(request.amount());

        AccountEntity updatedAccount = new AccountEntity(oldAccount.getUuid(),
                oldAccount.getAccountNumber(),
                newBalance,
                oldAccount.getCurrency(),
                oldAccount.getCreatedAt());
        return accountDao.save(updatedAccount);
    }
}
