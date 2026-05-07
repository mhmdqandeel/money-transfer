package com.progressoft.aiva.induction.money.transfer.core.transaction.dao;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Creator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.math.BigDecimal;

public interface TransactionCreator extends Creator<TransactionIdentity> {
    TransactionCreator debitAccount(AccountIdentity debitAccount);
    TransactionCreator amount(BigDecimal amount);
    TransactionCreator beneficiaryType(BeneficiaryType beneficiaryType);
    TransactionCreator beneficiaryValue(String beneficiaryValue);
    TransactionIdentity create();
}
