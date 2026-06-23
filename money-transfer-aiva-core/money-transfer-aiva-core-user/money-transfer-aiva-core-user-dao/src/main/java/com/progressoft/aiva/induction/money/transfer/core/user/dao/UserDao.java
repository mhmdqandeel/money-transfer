package com.progressoft.aiva.induction.money.transfer.core.user.dao;

import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Dao;

import java.util.Optional;

public interface UserDao extends Dao<UserIdentity, UserCreator, UserUpdater> {

    Optional<UserIdentity> findByUsername(String username);

    @Override
    default UserCreator creator(){
        throw new UnsupportedOperationException("Can not create User");
    }

    @Override
    default UserUpdater updater(UserIdentity identity){
        throw new UnsupportedOperationException("Can not update User");
    }
}
