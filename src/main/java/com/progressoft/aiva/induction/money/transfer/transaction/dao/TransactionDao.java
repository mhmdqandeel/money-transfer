package com.progressoft.aiva.induction.money.transfer.transaction.dao;

import com.progressoft.aiva.induction.money.transfer.transaction.entity.TransactionEntity;

public interface TransactionDao {
    TransactionEntity save(TransactionEntity transactionEntity);
}
