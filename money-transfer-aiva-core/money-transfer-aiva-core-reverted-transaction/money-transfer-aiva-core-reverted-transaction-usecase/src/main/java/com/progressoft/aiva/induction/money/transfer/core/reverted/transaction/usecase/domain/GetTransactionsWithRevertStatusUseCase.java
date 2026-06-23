package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetTransactionsWithRevertStatusUseCase implements FunctionalUseCase<List<TransactionIdentity>, List<TransactionDto>> {

    private final RevertedTransactionDao revertedTransactionDao;

    @Override
    public List<TransactionDto> execute(List<TransactionIdentity> request) {

        return request.stream()
                .map(transactionIdentity -> {
                    boolean exists = revertedTransactionDao.isExists(transactionIdentity.getUuid());

                    return new TransactionDto(
                            transactionIdentity.getUuid(),
                            transactionIdentity.getDebitAccount().getAccountNumber(),
                            transactionIdentity.getAmount(),
                            transactionIdentity.getBeneficiaryValue(),
                            transactionIdentity.getBeneficiaryType().name(),
                            transactionIdentity.getCreatedAt(),
                            exists
                    );
                })
                .toList();
    }
}
