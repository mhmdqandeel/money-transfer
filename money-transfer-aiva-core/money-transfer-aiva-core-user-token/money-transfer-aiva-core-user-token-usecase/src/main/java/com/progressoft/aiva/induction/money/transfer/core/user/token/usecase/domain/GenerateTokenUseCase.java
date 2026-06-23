package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenGenerator;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.dto.TokenPayload;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class GenerateTokenUseCase implements FunctionalUseCase<UserIdentity, String> {

    private final UserTokenDao userTokenDao;
    private final long expirationMinutes;
    private final int numberOfTokensToKeep;
    private final TransactionExecuter transactionExecuter;
    private final TokenGenerator tokenGenerator;

    @Override
    public String execute(UserIdentity user) {
        return transactionExecuter.execute(() -> {
            userTokenDao.updateActiveTokenWithLimit(user.getUuid(), numberOfTokensToKeep - 1);

            UserTokenIdentity entity = userTokenDao.creator()
                    .user(user)
                    .lastUsedAt(LocalDateTime.now())
                    .create();

            userTokenDao.save(entity);

            TokenPayload tokenPayload = new TokenPayload(entity.getUuid(),
                    user.getUsername(),
                    user.getType().name(),
                    LocalDateTime.now().plusMinutes(expirationMinutes));

            return tokenGenerator.generate(tokenPayload);
        });
    }
}

