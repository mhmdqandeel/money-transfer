package com.progressoft.aiva.induction.money.transfer.core.user.token.dao;

import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Updater;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;

import java.time.LocalDateTime;

public interface UserTokenUpdater extends Updater<UserTokenIdentity> {
    UserTokenUpdater status(TokenStatus status);
    UserTokenUpdater lastUsedAt(LocalDateTime lastUsedAt);
}
