package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.DomainRevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.util.List;

public interface RevertedTransactionUseCaseDomainFactory {

    FunctionalUseCase<DomainRevertTransactionRequest, String> domainRevertTransactionUseCase();

        FunctionalUseCase<List<TransactionIdentity>, List<TransactionDto>> getTransactionsWithRevertStatusUseCase();
}
