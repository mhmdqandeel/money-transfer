package com.progressoft.aiva.induction.money.transfer.core.shared.exception;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;

public class ServerInternalError extends ApplicationException {
    public ServerInternalError(String errorMessage) {
        super(DefaultErrorMessage.of("", errorMessage));
    }

    public ServerInternalError(ErrorMessage error, Object... args) {
        super(error, args);
    }
}
