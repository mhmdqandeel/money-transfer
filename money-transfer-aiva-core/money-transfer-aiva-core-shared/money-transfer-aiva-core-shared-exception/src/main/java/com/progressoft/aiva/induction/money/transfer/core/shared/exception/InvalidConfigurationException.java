package com.progressoft.aiva.induction.money.transfer.core.shared.exception;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:51, Sunday, 4/19/26**
 */
public class InvalidConfigurationException extends ApplicationException {
    public InvalidConfigurationException(ErrorMessage error) {
        super(error);
    }

    public InvalidConfigurationException(ErrorMessage error, Object... args) {
        super(error, args);
    }
}
