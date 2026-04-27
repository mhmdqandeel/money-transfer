package com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;

import java.math.BigDecimal;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:46, Sunday, 4/26/26**
 */
public record DeductAmountRequest(AccountIdentity account,
                                  BigDecimal amount) {
}
