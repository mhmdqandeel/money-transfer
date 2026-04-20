package com.progressoft.aiva.induction.money.transfer.account.usecase;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.account.errors.AccountErrors;
import com.progressoft.aiva.induction.money.transfer.account.function.fakes.FakeAccountDao;
import com.progressoft.aiva.induction.money.transfer.account.usecase.domain.FindAccountByAccountNumberUseCase;
import com.progressoft.aiva.induction.money.transfer.shared.exception.NotAcceptableException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FindAccountByAccountNumberUseCaseTest {

    @Test
    void givenNonExistingAccountsAccountNumber_whenFindAccount_thenThrowException() {
        String accountNumber = "123";
        FakeAccountDao fakeDao = new FakeAccountDao();
        FindAccountByAccountNumberUseCase findAccountByAccountNumberUseCase = new FindAccountByAccountNumberUseCase(fakeDao);
        NotAcceptableException exception = assertThrows(NotAcceptableException.class, () -> findAccountByAccountNumberUseCase.execute(accountNumber));

        assertEquals(AccountErrors.ACCOUNT_NOT_FOUND, exception.getError());
        assertEquals(1, fakeDao.getFindByAccountNumberCounter());
        assertEquals(accountNumber, fakeDao.getFindByAccountNumberArg());
    }

    @Test
    void givenExistingAccountAccountNumber_whenFindAccount_thenReturnAccountDto() {
        AccountEntity account = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        List<AccountEntity> accounts = List.of(account);

        FakeAccountDao fakeDao = new FakeAccountDao(accounts);
        FindAccountByAccountNumberUseCase findAccountByAccountNumberUseCase = new FindAccountByAccountNumberUseCase(fakeDao);

        AccountEntity accountRetrieved = assertDoesNotThrow(() -> findAccountByAccountNumberUseCase.execute(account.getAccountNumber()));
        assertEquals(account, accountRetrieved);
        assertEquals(1, fakeDao.getFindByAccountNumberCounter());
        assertEquals(account.getAccountNumber(), fakeDao.getFindByAccountNumberArg());

    }


}