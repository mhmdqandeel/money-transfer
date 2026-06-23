package com.progressoft.aiva.induction.money.transfer.core.user.token.function.impl.errors;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserTokenErrors implements ErrorMessage{
    INVALID_TOKEN("MT-USERTKN-UCASE-1000","User token not found"),
    EXPIRED_TOKEN("MT-USERTKN-UCASE-2000","User token expired");

    private final String code;
    private final String message;
}