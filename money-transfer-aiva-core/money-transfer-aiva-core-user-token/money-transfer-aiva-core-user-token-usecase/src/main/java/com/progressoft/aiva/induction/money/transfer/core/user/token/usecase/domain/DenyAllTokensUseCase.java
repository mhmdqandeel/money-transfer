package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.request.DenyAllTokensRequest;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DenyAllTokensUseCase implements ConsumerUseCase<DenyAllTokensRequest> {

    private final UserTokenDao userTokenDao;

    @Override
    public void execute(DenyAllTokensRequest request) {
        userTokenDao.updateAllTokensStatusByUserUuid(request.userUuid(), TokenStatus.DENIED);
    }
}