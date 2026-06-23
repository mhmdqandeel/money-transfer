package com.progressoft.aiva.induction.money.transfer.core.user.token.factory.request;

import com.progressoft.aiva.induction.money.transfer.core.user.embeded.entity.UserType;

public record ValidateUserRoleRequest(String token,
                                      UserType role) {
}
