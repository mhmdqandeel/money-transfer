package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.errors;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserTokenErrors implements ErrorMessage{
    USER_TOKEN_NOT_FOUND("MT-USERTKN-UCASE-1000","User token not found"),
    USER_TOKEN_EXPIRED("MT-USERTKN-UCASE-2000","User token expired"),
    USER_TOKEN_IS_IDLE("MT-USERTKN-UCASE-3000","User token is idle"),
    USER_DOSE_NOT_HAVE_PERMISSION("MT-USERTKN-UCASE-4000","User doesn't have permission");

    private final String code;
    private final String message;
}