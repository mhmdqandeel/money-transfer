package com.progressoft.aiva.induction.money.transfer.core.user.token.dao;

import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Dao;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;

import java.util.List;
import java.util.Optional;

public interface UserTokenDao extends Dao<UserTokenIdentity, UserTokenCreator, UserTokenUpdater> {


    Optional<UserTokenIdentity> findByUuidAndStatus(String token, TokenStatus status);

    List<UserTokenIdentity> saveAll(List<UserTokenIdentity> entities);

    int updateActiveTokenWithLimit(String userId, int limit);

    int updateAllTokensStatusByUserUuid(String userId, TokenStatus status);
}