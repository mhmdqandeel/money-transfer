package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.entity.RevertedTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RevertedTransactionRepository extends JpaRepository<RevertedTransaction, String> {
}
