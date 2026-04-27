package com.progressoft.aiva.induction.money.transfer.core.transaction.dao;


import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Dao;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface TransactionDao extends Dao<TransactionEntity> {

    Paged<TransactionEntity> findAll(Page page,
                                     Instant createdFrom,
                                     Instant createdTo);
}
