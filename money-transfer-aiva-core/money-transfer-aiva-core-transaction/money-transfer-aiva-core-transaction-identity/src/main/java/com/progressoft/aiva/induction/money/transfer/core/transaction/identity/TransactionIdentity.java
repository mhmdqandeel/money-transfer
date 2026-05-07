package com.progressoft.aiva.induction.money.transfer.core.transaction.identity;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.identity.Identity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;

import java.math.BigDecimal;


/**
 * @author By **Saif Al-Naimat**
 * @at **16:09, Monday, 4/27/26**
 */
public interface TransactionIdentity extends Identity {
    AccountIdentity getDebitAccount();
    BigDecimal getAmount();
    BeneficiaryType getBeneficiaryType();
    String getBeneficiaryValue();

}
