package com.progressoft.aiva.induction.money.transfer.core.transaction.dao;


import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Dao;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;

import java.time.Instant;

public interface TransactionDao extends Dao<TransactionIdentity, TransactionCreator, TransactionUpdater> {

    Paged<TransactionIdentity> findAll(Page page,
                                       Instant createdFrom,
                                       Instant createdTo);
}
