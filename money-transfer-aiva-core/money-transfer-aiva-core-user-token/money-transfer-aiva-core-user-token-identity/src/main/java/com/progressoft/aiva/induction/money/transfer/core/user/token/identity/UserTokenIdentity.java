package com.progressoft.aiva.induction.money.transfer.core.user.token.identity;

import com.progressoft.aiva.induction.money.transfer.core.shared.identity.Identity;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;

import java.time.LocalDateTime;

public interface UserTokenIdentity extends Identity {

    UserIdentity getUser();

    TokenStatus getStatus();

    LocalDateTime getLastUsedAt();
}