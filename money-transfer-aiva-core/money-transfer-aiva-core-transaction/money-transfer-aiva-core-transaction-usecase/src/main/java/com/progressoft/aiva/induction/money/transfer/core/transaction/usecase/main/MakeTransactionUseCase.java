package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ServerInternalError;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.UUID;


/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
@AllArgsConstructor
public class MakeTransactionUseCase implements FunctionalUseCase<MakeTransactionRequest, String> {
    private final AmountValidator amountValidator;
    private final List<BeneficiaryValidator> beneficiaryValidators;
    private final AccountUseCaseDomainFactory accountUseCaseDomainFactory;
    private final TransactionDao transactionDao;

    @Override
    public String execute(MakeTransactionRequest request) {
        amountValidator.validate(request.amount());
        beneficiaryValidators.stream()
                .filter(validator -> validator.type().equals(request.beneficiaryType()))
                .findFirst()
                .orElseThrow(() -> new ServerInternalError("Undefined Beneficiary Type: " + request.beneficiaryType()))
                .validate(request.beneficiaryValue());

        AccountEntity account = accountUseCaseDomainFactory.findAccountByAccountNumberUseCase()
                .execute(request.debitAccountNo());

        AccountEntity updatedAccount = accountUseCaseDomainFactory.deductAmountUseCase()
                .execute(new DeductAmountRequest(account, request.amount()));
        TransactionEntity savedTransaction = transactionDao.save(
                new TransactionEntity(UUID.randomUUID().toString(),
                        updatedAccount,
                        request.amount(),
                        request.beneficiaryType(),
                        request.beneficiaryValue(),
                        Instant.now()));
        return savedTransaction.getUuid();
    }


}
