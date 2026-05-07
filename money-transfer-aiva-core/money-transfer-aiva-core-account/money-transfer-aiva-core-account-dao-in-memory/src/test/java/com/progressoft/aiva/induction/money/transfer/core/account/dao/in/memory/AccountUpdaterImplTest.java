package com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class AccountUpdaterImplTest {

    @Test
    void givenAccountIdentity_whenUpdateBalance_thenReturnCorrectBalance() {
        AccountEntity account = new AccountEntity(
                "123",
                "123",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );
        AccountUpdaterImpl updater = new AccountUpdaterImpl(account);
        AccountIdentity updatedAccount = updater.balance(BigDecimal.valueOf(200)).update();

        assertEquals(account.getAccountNumber(), updatedAccount.getAccountNumber());
        assertEquals(BigDecimal.valueOf(200), updatedAccount.getBalance());
        assertEquals(account.getUuid(), updatedAccount.getUuid());
        assertEquals(account.getCurrency(), updatedAccount.getCurrency());
        assertEquals(account.getCreatedAt(), updatedAccount.getCreatedAt());
    }
}