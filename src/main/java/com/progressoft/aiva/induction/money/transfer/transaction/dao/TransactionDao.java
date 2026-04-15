package com.progressoft.aiva.induction.money.transfer.transaction.dao;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.transaction.entity.TransactionEntity;

import java.util.List;
import java.util.Optional;

public interface TransactionDao {
    TransactionEntity save(TransactionEntity transactionEntity);

    Optional<TransactionEntity> find(String uuid);
}
