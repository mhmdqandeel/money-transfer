package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class AccountCreatorImplTest {

    @Test
    void givenAccountAttributes_whenCreate_thenReturnAccount() {
        AccountEntity account = new AccountEntity(
                "123",
                "123",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        AccountIdentity outputAccount = new AccountCreatorImpl()
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .currency(account.getCurrency())
                .create();

        assertEquals(account.getAccountNumber(), outputAccount.getAccountNumber());
        assertEquals(account.getCurrency(), outputAccount.getCurrency());
        assertEquals(account.getCurrency(), outputAccount.getCurrency());
    }
}