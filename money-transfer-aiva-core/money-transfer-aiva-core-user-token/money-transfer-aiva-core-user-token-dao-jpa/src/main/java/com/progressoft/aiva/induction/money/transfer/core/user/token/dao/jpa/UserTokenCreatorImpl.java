package com.progressoft.aiva.induction.money.transfer.core.user.token.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.user.entity.User;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenCreator;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.entity.UserToken;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public class UserTokenCreatorImpl implements UserTokenCreator {
    private UserIdentity user;
    private LocalDateTime lastUsedAt;

    @Override
    public UserTokenCreator user(UserIdentity user) {
        this.user = user;
        return this;
    }

    @Override
    public UserTokenCreator lastUsedAt(LocalDateTime lastUsedAt) {
        this.lastUsedAt = lastUsedAt;

        System.out.println("lastUsedAt: " + lastUsedAt);

        return this;
    }

    @Override
    public UserTokenIdentity create() {
        System.out.println(this.lastUsedAt);
        return new UserToken(UUID.randomUUID().toString(),
                (User) user,
                Instant.now(),
                TokenStatus.ACTIVE,
                lastUsedAt);
    }
}
