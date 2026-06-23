package com.progressoft.aiva.induction.money.transfer.core.shared.exception;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;

public class InvalidConfigurationException extends ApplicationException {
    public InvalidConfigurationException(ErrorMessage error) {
        super(error);
    }

    public InvalidConfigurationException(ErrorMessage error, Object... args) {
        super(error, args);
    }
}
