package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ServerInternalError;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import lombok.AllArgsConstructor;

import java.util.List;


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

        AccountIdentity account = accountUseCaseDomainFactory.findAccountByAccountNumberUseCase()
                .execute(request.debitAccountNo());

        AccountIdentity updatedAccount = accountUseCaseDomainFactory.deductAmountUseCase()
                .execute(new DeductAmountRequest(account, request.amount()));

        TransactionIdentity savedTransaction = transactionDao.save(
                transactionDao.creator()
                        .amount(request.amount())
                        .debitAccount(updatedAccount)
                        .beneficiaryType(request.beneficiaryType())
                        .beneficiaryValue(request.beneficiaryValue())
                        .create()
        );

        return savedTransaction.getUuid();
    }


}
