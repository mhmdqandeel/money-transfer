package com.progressoft.aiva.induction.money.transfer.transaction.usecase;

import com.progressoft.aiva.induction.money.transfer.shared.exception.ServerInternalError;
import com.progressoft.aiva.induction.money.transfer.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.transaction.usecase.dto.MakeTransactionRequest;
import lombok.AllArgsConstructor;

import java.util.List;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
@AllArgsConstructor
public class MakeTransactionUseCase {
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

    public void makeTransaction(MakeTransactionRequest request) {
        amountValidator.validate(request.amount());
        beneficiaryValidators.stream()
                .filter(validator -> validator.type().equals(request.beneficiaryType()))
                .findFirst()
                .orElseThrow(() -> new ServerInternalError("Undefined Beneficiary Type: " + request.beneficiaryType()))
                .validate(request.beneficiaryValue());



    }


}
