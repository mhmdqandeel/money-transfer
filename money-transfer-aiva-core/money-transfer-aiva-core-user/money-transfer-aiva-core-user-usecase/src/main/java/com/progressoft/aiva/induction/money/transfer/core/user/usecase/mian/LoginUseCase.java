package com.progressoft.aiva.induction.money.transfer.core.user.usecase.mian;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.UnauthorizedException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.dao.UserDao;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LoginRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.response.LoginResponse;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.UserTokenUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.usecase.errors.UserErrors;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class LoginUseCase implements FunctionalUseCase<LoginRequest, LoginResponse> {

    private final UserDao userDao;
    private final UserTokenUseCaseDomainFactory useCaseDomainFactory;

    @Override
    public LoginResponse execute(LoginRequest request) {
        UserIdentity user = userDao.findByUsername(request.username())
                .orElseThrow(() -> new UnauthorizedException(UserErrors.USER_NOT_FOUND));

        if (!user.getPassword().equals(request.password())) {
            throw new UnauthorizedException(UserErrors.PASSWORD_NOT_MATCH);
        }

        String token = useCaseDomainFactory.generateTokenUseCase().execute(user);

        return new LoginResponse(token);
    }
}
