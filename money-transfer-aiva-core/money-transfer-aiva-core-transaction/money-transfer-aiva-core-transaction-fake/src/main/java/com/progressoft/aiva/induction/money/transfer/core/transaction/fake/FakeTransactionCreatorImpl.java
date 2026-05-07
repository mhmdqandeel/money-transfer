package com.progressoft.aiva.induction.money.transfer.core.transaction.fake;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class FakeTransactionCreatorImpl implements TransactionCreator {
    public AccountIdentity debitAccount;
    public BigDecimal amount;
    public BeneficiaryType beneficiaryType;
    public String beneficiaryValue;

    public int debitAccountCounter = 0;
    public int amountCounter = 0;
    public int beneficiaryTypeCounter = 0;
    public int beneficiaryValueCounter = 0;
    public int createCounter = 0;

    public FakeTransactionCreatorImpl debitAccount(AccountIdentity debitAccount) {
        debitAccountCounter++;
        this.debitAccount=debitAccount;
        return this;
    }

    public FakeTransactionCreatorImpl amount(BigDecimal amount) {
        amountCounter++;
        this.amount = amount;
        return this;
    }

    public FakeTransactionCreatorImpl beneficiaryType(BeneficiaryType beneficiaryType) {
        beneficiaryTypeCounter++;
        this.beneficiaryType = beneficiaryType;
        return this;
    }

    public FakeTransactionCreatorImpl beneficiaryValue(String beneficiaryValue) {
        beneficiaryValueCounter++;
        this.beneficiaryValue = beneficiaryValue;
        return this;
    }

    public TransactionIdentity create() {
        createCounter++;
        return new FakeTransactionIdentityImpl(
                UUID.randomUUID().toString(),
                debitAccount,
                amount,
                beneficiaryType,
                beneficiaryValue,
                Instant.now()
        );
    }
}
