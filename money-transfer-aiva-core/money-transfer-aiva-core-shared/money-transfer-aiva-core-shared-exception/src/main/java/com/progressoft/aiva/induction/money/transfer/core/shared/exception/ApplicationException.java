package com.progressoft.aiva.induction.money.transfer.core.shared.exception;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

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
