package com.progressoft.aiva.induction.money.transfer.transaction.usecase;

import com.progressoft.aiva.induction.money.transfer.transaction.usecase.dto.MakeTransactionRequest;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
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

    public void makeTransaction(MakeTransactionRequest request) {
        // validate(request);

        // fetchAccount(accountNo)
        // deduct(Account, amount)

        // Create & Save Transaction
    }


}
