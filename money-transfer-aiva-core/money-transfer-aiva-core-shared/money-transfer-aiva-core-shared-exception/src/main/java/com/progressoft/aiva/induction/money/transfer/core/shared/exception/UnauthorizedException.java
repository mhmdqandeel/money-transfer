package com.progressoft.aiva.induction.money.transfer.core.shared.exception;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;

public class UnauthorizedException extends ApplicationException {
    public UnauthorizedException(ErrorMessage error) {
        super(error);
    }

    public UnauthorizedException(ErrorMessage error, Object... args) {
        super(error, args);
    }

}
