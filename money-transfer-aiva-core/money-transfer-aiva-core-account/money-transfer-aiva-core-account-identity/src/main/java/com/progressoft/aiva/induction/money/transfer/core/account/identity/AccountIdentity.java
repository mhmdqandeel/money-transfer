package com.progressoft.aiva.induction.money.transfer.core.account.identity;

import com.progressoft.aiva.induction.money.transfer.core.shared.identity.Identity;

import java.math.BigDecimal;

public interface AccountIdentity extends Identity {
    String getAccountNumber();

    BigDecimal getBalance();

    String getCurrency();
}
