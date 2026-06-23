package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Dao;

public interface RevertedTransactionDao extends Dao<RevertedTransactionIdentity, RevertedTransactionCreator, RevertedTransactionUpdater> {

    @Override
    default RevertedTransactionUpdater updater(RevertedTransactionIdentity identity){
        throw new UnsupportedOperationException("Can not update Reverted transaction");
    }

    boolean isExists(String uuid);
}
