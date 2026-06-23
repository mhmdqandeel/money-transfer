package com.progressoft.aiva.induction.money.transfer.core.user.token.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenUpdater;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.entity.UserToken;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class UserTokenUpdaterImpl implements UserTokenUpdater {

    private final UserToken userToken;

    @Override
    public UserTokenUpdater status(TokenStatus status) {
        userToken.setStatus(status);
        return this;
    }

    @Override
    public UserTokenUpdater lastUsedAt(LocalDateTime lastUsedAt) {
        userToken.setLastUsedAt(lastUsedAt);
        return this;
    }

    @Override
    public UserTokenIdentity update() {
        return userToken;
    }
}
