package com.progressoft.aiva.induction.money.transfer.core.account.dao;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Creator;

import java.math.BigDecimal;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:22, Monday, 4/27/26**
 */
public interface AccountCreator extends Creator<AccountIdentity> {
    AccountCreator accountNumber(String accountNumber);

    AccountCreator balance(BigDecimal balance);

    AccountCreator currency(String currency);

}
