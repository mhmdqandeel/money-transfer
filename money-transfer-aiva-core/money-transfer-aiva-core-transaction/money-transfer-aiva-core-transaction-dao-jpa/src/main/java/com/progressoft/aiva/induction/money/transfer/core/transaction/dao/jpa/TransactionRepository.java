package com.progressoft.aiva.induction.money.transfer.core.transaction.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.Transaction;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;

public interface TransactionRepository extends JpaRepository<Transaction, String> {

    Page<TransactionIdentity> findAllByCreatedAtBetween(Instant createdAtAfter, Instant createdAtBefore, Pageable pageable);
}
