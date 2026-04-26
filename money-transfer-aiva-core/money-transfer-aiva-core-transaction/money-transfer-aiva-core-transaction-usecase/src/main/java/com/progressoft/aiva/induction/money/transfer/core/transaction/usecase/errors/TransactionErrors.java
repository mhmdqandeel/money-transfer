package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.errors;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:39, Sunday, 4/26/26**
 */
@Getter
@AllArgsConstructor
public enum TransactionErrors implements ErrorMessage {
    ;
    private final String code;
    private final String message;

}
