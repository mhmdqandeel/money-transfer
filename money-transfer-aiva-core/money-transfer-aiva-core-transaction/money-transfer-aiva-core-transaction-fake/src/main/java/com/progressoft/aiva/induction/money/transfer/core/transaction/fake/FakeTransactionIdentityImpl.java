package com.progressoft.aiva.induction.money.transfer.core.transaction.fake;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.entity.Entity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
public class FakeTransactionIdentityImpl extends Entity implements TransactionIdentity {

    private AccountIdentity debitAccount;
    private BigDecimal amount;
    private BeneficiaryType beneficiaryType;
    private String beneficiaryValue;

    public FakeTransactionIdentityImpl(String uuid,
                                       AccountIdentity debitAccount,
                                       BigDecimal amount,
                                       BeneficiaryType beneficiaryType,
                                       String beneficiaryValue,
                                       Instant createdAt) {
        super(uuid, createdAt);
        this.debitAccount = debitAccount;
        this.amount = amount;
        this.beneficiaryType = beneficiaryType;
        this.beneficiaryValue = beneficiaryValue;
    }
}
