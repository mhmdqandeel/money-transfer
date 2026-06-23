package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.UnauthorizedException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.embeded.entity.UserType;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.request.ValidateUserRoleRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenVerifier;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.errors.UserTokenErrors;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ValidateUserRoleUseCase implements ConsumerUseCase<ValidateUserRoleRequest> {

    private final UserTokenDao userTokenDao;
    private final TokenVerifier tokenVerifier;

    @Override
    public void execute(ValidateUserRoleRequest request) {

        String userTokenId = tokenVerifier.verify(request.token());

        UserTokenIdentity userToken = userTokenDao
                .findByUuidAndStatus(
                        userTokenId,
                        TokenStatus.ACTIVE
                )
                .orElseThrow(() -> new UnauthorizedException(UserTokenErrors.USER_TOKEN_NOT_FOUND));

        UserType actualRole = userToken.getUser().getType();

        if (actualRole != request.role()) {
            throw new UnauthorizedException(UserTokenErrors.USER_DOSE_NOT_HAVE_PERMISSION);
        }
    }
}