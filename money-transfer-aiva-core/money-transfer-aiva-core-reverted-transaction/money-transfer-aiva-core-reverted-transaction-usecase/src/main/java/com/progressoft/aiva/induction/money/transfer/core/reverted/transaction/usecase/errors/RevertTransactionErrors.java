package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.errors;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RevertTransactionErrors implements ErrorMessage {

    REVERT_TRANSACTION_ALREADY_EXIST("MT-REVTRANS-UCASE-1000", "The Revert transaction already exits");

    private final String code;
    private final String message;
}
