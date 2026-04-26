package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ServerInternalError;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.dto.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import lombok.AllArgsConstructor;

import java.util.List;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
@AllArgsConstructor
public class MakeTransactionUseCase implements FunctionalUseCase<MakeTransactionRequest, String> {
    /*
        - Validate Input ( Debt AccountNo, Amount, Beneficiary )
            - Amount should be within range [1.0, 5000.0]
            - Beneficiary [ Value and Type ]

            - AccountNo should exist
            - Account should have enough balance

       - Balance Deduction

       - Create and Save the Transaction
     */

    private final AmountValidator amountValidator;
    private final List<BeneficiaryValidator> beneficiaryValidators;
    private final AccountUseCaseDomainFactory accountUseCaseDomainFactory;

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

        return null;
    }


}
