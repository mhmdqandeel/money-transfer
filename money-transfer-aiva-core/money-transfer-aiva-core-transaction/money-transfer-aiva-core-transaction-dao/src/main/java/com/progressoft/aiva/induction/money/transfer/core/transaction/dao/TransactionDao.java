package com.progressoft.aiva.induction.money.transfer.core.transaction.dao;


import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;

import java.util.Optional;

public interface TransactionDao {
    TransactionEntity save(TransactionEntity transactionEntity);

    Optional<TransactionEntity> find(String uuid);
}
