package com.progressoft.aiva.induction.money.transfer.core.account.identity;

import com.progressoft.aiva.induction.money.transfer.core.shared.identity.Identity;

import java.math.BigDecimal;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:09, Monday, 4/27/26**
 */
public interface AccountIdentity extends Identity {
    String getAccountNumber();

    BigDecimal getBalance();

    String getCurrency();
}
