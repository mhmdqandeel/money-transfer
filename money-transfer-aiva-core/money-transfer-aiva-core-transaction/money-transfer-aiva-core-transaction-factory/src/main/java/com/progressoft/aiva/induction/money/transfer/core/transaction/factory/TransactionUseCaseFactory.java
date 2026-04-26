package com.progressoft.aiva.induction.money.transfer.core.transaction.factory;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.response.TransactionDto;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:20, Sunday, 4/26/26**
 */
public interface TransactionUseCaseFactory {
    FunctionalUseCase<MakeTransactionRequest, String> makeTransactionUseCase();

    FunctionalUseCase<PageRequest<ListTransactionsRequest>, PageResponse<TransactionDto>> listTransactionsUseCase();
}
