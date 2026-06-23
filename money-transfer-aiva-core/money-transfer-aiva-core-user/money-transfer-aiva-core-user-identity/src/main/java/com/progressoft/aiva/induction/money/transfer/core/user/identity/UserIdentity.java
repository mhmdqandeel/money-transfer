package com.progressoft.aiva.induction.money.transfer.core.user.identity;

import com.progressoft.aiva.induction.money.transfer.core.shared.identity.Identity;
import com.progressoft.aiva.induction.money.transfer.core.user.embeded.entity.UserType;

public interface UserIdentity extends Identity {
    String getUsername();

    String getPassword();

    UserType getType();
}
