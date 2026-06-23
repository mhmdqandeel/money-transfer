package com.progressoft.aiva.induction.money.transfer.core.user.token.dao;

import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Creator;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;

import java.time.LocalDateTime;

public interface UserTokenCreator extends Creator<UserTokenIdentity> {
    UserTokenCreator user(UserIdentity user);

    UserTokenCreator lastUsedAt(LocalDateTime lastUsedAt);
}
