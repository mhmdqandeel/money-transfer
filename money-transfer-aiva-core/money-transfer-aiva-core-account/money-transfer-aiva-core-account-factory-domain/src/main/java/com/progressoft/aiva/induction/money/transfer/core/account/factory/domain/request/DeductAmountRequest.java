package com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;

import java.math.BigDecimal;


public record DeductAmountRequest(AccountIdentity account,
                                  BigDecimal amount) {
}
