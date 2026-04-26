package com.progressoft.aiva.induction.money.transfer.core.transaction.factory;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.dto.MakeTransactionRequest;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:20, Sunday, 4/26/26**
 */
public interface TransactionUseCaseFactory {
    FunctionalUseCase<MakeTransactionRequest, String> makeTransactionUseCase();
}
