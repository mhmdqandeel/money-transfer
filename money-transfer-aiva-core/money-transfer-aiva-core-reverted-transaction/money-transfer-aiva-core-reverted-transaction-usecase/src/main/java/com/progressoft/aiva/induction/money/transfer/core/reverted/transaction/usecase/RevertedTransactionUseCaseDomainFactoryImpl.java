package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.RevertedTransactionUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.DomainRevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.domain.GetTransactionsWithRevertStatusUseCase;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.domain.RevertTransactionUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.util.List;

public class RevertedTransactionUseCaseDomainFactoryImpl implements RevertedTransactionUseCaseDomainFactory {

    private final RevertTransactionUseCase revertTransactionUseCase;
    private final GetTransactionsWithRevertStatusUseCase getTransactionsWithRevertStatusUseCase;

    public RevertedTransactionUseCaseDomainFactoryImpl(RevertedTransactionDao revertedTransactionDao,
                                                       AccountUseCaseDomainFactory accountUseCaseDomainFactory) {
        this.revertTransactionUseCase = new RevertTransactionUseCase(revertedTransactionDao, accountUseCaseDomainFactory);
        this.getTransactionsWithRevertStatusUseCase = new GetTransactionsWithRevertStatusUseCase(revertedTransactionDao);
    }

    @Override
    public FunctionalUseCase<DomainRevertTransactionRequest, String> domainRevertTransactionUseCase() {
        return revertTransactionUseCase;
    }

    @Override
    public FunctionalUseCase<List<TransactionIdentity>, List<TransactionDto>> getTransactionsWithRevertStatusUseCase() {
        return getTransactionsWithRevertStatusUseCase;
    }
}
