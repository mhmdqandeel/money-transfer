package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.RevertedTransactionUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.DomainRevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.RevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.errors.TransactionErrors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class RevertTransactionUseCase implements FunctionalUseCase<RevertTransactionRequest, String> {

    private final RevertedTransactionUseCaseDomainFactory revertedTransactionUseCaseDomainFactory;
    private final TransactionDao transactionDao;
    private final TransactionExecuter transactionExecuter;

    @Override
    public String execute(RevertTransactionRequest request) {
        return transactionExecuter.execute(() -> {
                    TransactionIdentity transaction = transactionDao.find(request.transactionUuid())
                            .orElseThrow(() -> new BadRequestException(TransactionErrors.TRANSACTION_NOT_FOUND));

                    log.info("account was founded");

                    DomainRevertTransactionRequest revertRequest =
                            new DomainRevertTransactionRequest(transaction, request.reason());

                    return revertedTransactionUseCaseDomainFactory.domainRevertTransactionUseCase().execute(revertRequest);
                }
        );
    }
}
