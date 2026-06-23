package com.progressoft.aiva.induction.money.transfer.presentation.web.user.controller;

import com.progressoft.aiva.induction.money.transfer.core.user.factory.UserUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LoginRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LogoutRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.response.LoginResponse;
import com.progressoft.aiva.induction.money.transfer.presentation.web.exception.handler.OnlyMessageHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/users")
@OnlyMessageHandler
public class UserController {

    private final UserUseCaseFactory userUseCaseFactory;

    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        return ResponseEntity.ok(
                userUseCaseFactory.loginUseCase().execute(request)
        );
    }

    @PostMapping("logout")
    public ResponseEntity<?> logout(@RequestBody @Valid LogoutRequest request) {
        userUseCaseFactory.logoutUseCase().execute(request);
        return ResponseEntity.ok().build();
    }
}