package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DepositRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.DomainRevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.errors.RevertTransactionErrors;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.NotAcceptableException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class RevertTransactionUseCase implements FunctionalUseCase<DomainRevertTransactionRequest, String> {

    private final RevertedTransactionDao revertedTransactionDao;
    private final AccountUseCaseDomainFactory accountUseCaseDomainFactory;

    @Override
    public String execute(DomainRevertTransactionRequest request) {
        boolean exists = revertedTransactionDao.isExists(request.transaction().getUuid());

        log.info("check if transaction exist");

        if (exists){
            throw new NotAcceptableException(RevertTransactionErrors.REVERT_TRANSACTION_ALREADY_EXIST);
        }

        accountUseCaseDomainFactory.depositAmountUseCase()
                .execute(new DepositRequest(request.transaction().getDebitAccount(),
                        request.transaction().getAmount()));

        log.info("deposit account");

        RevertedTransactionIdentity savedRevertTransaction = revertedTransactionDao.save(
                revertedTransactionDao.creator()
                        .transactionIdentity(request.transaction())
                        .reason(request.reason())
                        .create()
        );

        log.debug("save reverted transaction");

        return savedRevertTransaction.getUuid();
    }
}