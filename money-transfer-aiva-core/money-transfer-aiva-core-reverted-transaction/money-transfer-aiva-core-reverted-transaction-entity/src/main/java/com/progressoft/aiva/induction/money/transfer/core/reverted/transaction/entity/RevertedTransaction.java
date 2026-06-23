package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.entity;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.entity.BaseEntity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.Transaction;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "reverted_transactions")
public class RevertedTransaction extends BaseEntity implements RevertedTransactionIdentity {

    private String reason;
    @OneToOne
    private Transaction transactionIdentity;

    public RevertedTransaction(String uuid,
                               Instant createdAt,
                               Transaction transactionIdentity,
                               String reason) {
        super(uuid, createdAt);
        this.transactionIdentity = transactionIdentity;
        this.reason = reason;
    }
}
