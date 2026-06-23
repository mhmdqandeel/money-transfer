package com.progressoft.aiva.induction.money.transfer.core.user.usecase.errors;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserErrors implements ErrorMessage {

    USER_NOT_FOUND("MT-USER-UCASE-1000", "User not found"),
    PASSWORD_NOT_MATCH("MT-USER-UCASE-2000", "Password not match");

    private final String code;
    private final String message;

}
