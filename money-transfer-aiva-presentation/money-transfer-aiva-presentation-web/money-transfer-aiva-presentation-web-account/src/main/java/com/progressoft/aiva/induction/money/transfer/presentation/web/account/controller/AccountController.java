package com.progressoft.aiva.induction.money.transfer.presentation.web.account.controller;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.AccountUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountUseCaseFactory accountUseCaseFactory;

    @GetMapping
    public ResponseEntity<List<AccountEntityDto>> accountsList() {
        return ResponseEntity.ok()
                .body(accountUseCaseFactory.listAccountUseCase().execute());
    }
}
