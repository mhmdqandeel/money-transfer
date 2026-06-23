package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.Account;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.Transaction;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class TransactionCreatorImpl implements TransactionCreator {

    private Account debitAccount;
    private BigDecimal amount;
    private BeneficiaryType beneficiaryType;
    private String beneficiaryValue;

    @Override
    public TransactionCreator debitAccount(AccountIdentity debitAccount) {
        this.debitAccount = (Account) debitAccount;
        return this;
    }

    @Override
    public TransactionCreator amount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @Override
    public TransactionCreator beneficiaryType(BeneficiaryType beneficiaryType) {
        this.beneficiaryType = beneficiaryType;
        return this;
    }

    @Override
    public TransactionCreator beneficiaryValue(String beneficiaryValue) {
        this.beneficiaryValue = beneficiaryValue;
        return this;
    }

    @Override
    public TransactionIdentity create() {
        return new Transaction(
                UUID.randomUUID().toString(),
                debitAccount,
                amount,
                beneficiaryType,
                beneficiaryValue,
                Instant.now()
        );
    }
}
