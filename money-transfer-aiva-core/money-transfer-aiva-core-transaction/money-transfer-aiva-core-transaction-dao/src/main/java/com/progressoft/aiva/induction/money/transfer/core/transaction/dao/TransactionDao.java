package com.progressoft.aiva.induction.money.transfer.core.transaction.dao;


import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;

import java.time.Instant;
import java.util.Optional;

public interface TransactionDao {
    TransactionEntity save(TransactionEntity transactionEntity);

    Optional<TransactionEntity> find(String uuid);

    Page<TransactionEntity> findAll(int page,
                                    int size,
                                    Instant createdFrom,
                                    Instant createdTo);
}
