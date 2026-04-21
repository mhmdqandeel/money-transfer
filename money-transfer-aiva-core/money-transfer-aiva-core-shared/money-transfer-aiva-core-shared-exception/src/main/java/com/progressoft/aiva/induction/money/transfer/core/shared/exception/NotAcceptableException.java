package com.progressoft.aiva.induction.money.transfer.core.shared.exception;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
public class NotAcceptableException extends ApplicationException {
    public NotAcceptableException(ErrorMessage error) {
        super(error);
    }

    public NotAcceptableException(ErrorMessage error, Object... args) {
        super(error, args);
    }
}
