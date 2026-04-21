package com.progressoft.aiva.induction.money.transfer.core.shared.exception;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:54, Sunday, 4/19/26**
 */
@Getter
@AllArgsConstructor
public class ApplicationException extends RuntimeException {
    private final ErrorMessage error;

    public ApplicationException(ErrorMessage error,
                                Object... args) {
        this.error = DefaultErrorMessage.of(
                error.getCode(),
                String.format(error.getMessage(), args));
    }

}
