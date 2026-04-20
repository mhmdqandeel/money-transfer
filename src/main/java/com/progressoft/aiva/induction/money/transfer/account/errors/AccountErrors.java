package com.progressoft.aiva.induction.money.transfer.account.errors;

import com.progressoft.aiva.induction.money.transfer.shared.exception.data.ErrorMessage;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum AccountErrors implements ErrorMessage {
    ACCOUNT_NOT_FOUND("MT-ACNT-1000", "Account not Found");

    private final String code;
    private final String message;
}
