package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.UnauthorizedException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenVerifier;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.errors.UserTokenErrors;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class ValidateTokenUseCase implements ConsumerUseCase<String> {

    private static final long MAX_IDLE_MINUTES = 10;
    private final UserTokenDao userTokenDao;
    private final TokenVerifier tokenVerifier;

    @Override
    public void execute(String token) {

        String accessTokenId = tokenVerifier.verify(token);

        UserTokenIdentity userToken = userTokenDao
                .findByUuidAndStatus(accessTokenId, TokenStatus.ACTIVE)
                .orElseThrow(() -> new UnauthorizedException(UserTokenErrors.USER_TOKEN_NOT_FOUND));

        LocalDateTime now = LocalDateTime.now();


        if (userToken.getLastUsedAt()
                .isBefore(now.minusMinutes(MAX_IDLE_MINUTES))) {

            deny(userToken);
            throw new UnauthorizedException(UserTokenErrors.USER_TOKEN_IS_IDLE);
        }

        UserTokenIdentity userTokenIdentity = userTokenDao.updater(userToken)
                .lastUsedAt(now)
                .update();
        userTokenDao.save(userTokenIdentity);

    }

    private void deny(UserTokenIdentity token) {
        UserTokenIdentity userTokenIdentity = userTokenDao.updater(token)
                .status(TokenStatus.DENIED)
                .update();
        userTokenDao.save(userTokenIdentity);
    }
}