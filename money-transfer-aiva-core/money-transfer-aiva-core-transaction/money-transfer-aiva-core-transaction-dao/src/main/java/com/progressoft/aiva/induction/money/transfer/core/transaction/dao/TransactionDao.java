package com.progressoft.aiva.induction.money.transfer.core.transaction.dao;


import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;

import java.time.Instant;
import java.util.Optional;

public interface TransactionDao {
    // CRUD

    TransactionEntity save(TransactionEntity transactionEntity);

    Optional<TransactionEntity> find(String uuid);

    Paged<TransactionEntity> findAll(Page page,
                                     Instant createdFrom,
                                     Instant createdTo);
}
