package com.progressoft.aiva.induction.money.transfer.core.user.token.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenCreator;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenUpdater;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.entity.UserToken;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@RequiredArgsConstructor
public class JpaUserTokenDao implements UserTokenDao {

    private final UserTokenRepository userTokenRepository;

    @Override
    public UserTokenIdentity save(UserTokenIdentity entity) {
        System.out.println(entity.getLastUsedAt());
        return userTokenRepository.save((UserToken) entity);
    }

    @Override
    public Optional<UserTokenIdentity> find(String uuid) {
        return userTokenRepository.findById(uuid)
                .map(Function.identity());
    }

    @Override
    public List<UserTokenIdentity> findAll() {
        return List.copyOf(userTokenRepository.findAll());
    }


    @Override
    public Optional<UserTokenIdentity> findByUuidAndStatus(String uuid, TokenStatus status) {
        return userTokenRepository.findByUuidAndStatus(uuid, status);
    }

    @Override
    public List<UserTokenIdentity> saveAll(List<UserTokenIdentity> entities) {
        return List.copyOf(userTokenRepository.saveAll(entities.stream()
                .map(entity -> (UserToken) entity)
                .toList()));
    }

    @Override
    public int updateActiveTokenWithLimit(String userId, int limit) {
        return userTokenRepository.updateActiveTokenWithLimit(userId, limit);
    }

    @Override
    public int updateAllTokensStatusByUserUuid(String userId, TokenStatus status) {
        return userTokenRepository.updateAllTokensStatusByUserUuid(userId, status);
    }

    @Override
    public UserTokenCreator creator() {
        return new UserTokenCreatorImpl();
    }

    @Override
    public UserTokenUpdater updater(UserTokenIdentity identity) {
        return new UserTokenUpdaterImpl((UserToken) identity);
    }


}
