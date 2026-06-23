package com.progressoft.aiva.induction.money.transfer.core.transaction.factory;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.RevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;

public interface TransactionUseCaseFactory {
    FunctionalUseCase<MakeTransactionRequest, String> makeTransactionUseCase();

    FunctionalUseCase<PageRequest<ListTransactionsRequest>, PageResponse<TransactionDto>> listTransactionsUseCase();

    FunctionalUseCase<RevertTransactionRequest, String> revertTransactionUseCase();
}
