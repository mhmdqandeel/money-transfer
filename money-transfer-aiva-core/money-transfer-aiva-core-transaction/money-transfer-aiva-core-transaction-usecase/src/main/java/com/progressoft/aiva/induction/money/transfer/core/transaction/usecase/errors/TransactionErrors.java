package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.errors;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TransactionErrors implements ErrorMessage {

    TRANSACTION_NOT_FOUND("MT-TRANS-UCASE-1000", "The transaction not founded");

    private final String code;
    private final String message;

}
