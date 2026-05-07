package com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.errors.AccountErrors;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.fakes.FakeAccountDao;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.NotAcceptableException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindAccountByAccountNumberUseCaseTest {

    @Mock
    AccountDao dao;
    @Mock
    AccountIdentity accountIdentity;

    @InjectMocks
    FindAccountByAccountNumberUseCase findAccountByAccountNumberUseCase;

    @Captor
    ArgumentCaptor<String> accountNumberCaptor;

    @Test
    void givenTest_whenTest_thenTest() {
        String number = "1234567890";
        when(dao.findByAccountNumber(number)).thenReturn(Optional.of(accountIdentity));
        findAccountByAccountNumberUseCase.execute(number);
        verify(dao, only()).findByAccountNumber(accountNumberCaptor.capture());
        assertEquals(number, accountNumberCaptor.getValue());
        when(dao.findByAccountNumber("123")).thenReturn(Optional.of(accountIdentity)).thenCallRealMethod();
    }


    @Test
    void givenNonExistingAccountsAccountNumber_whenFindAccount_thenThrowException() {
        String number = "1234567890";
        when(dao.findByAccountNumber(number)).thenReturn(Optional.empty());
        NotAcceptableException exception = assertThrows(NotAcceptableException.class, () -> findAccountByAccountNumberUseCase.execute(number));
        assertEquals(AccountErrors.ACCOUNT_NOT_FOUND, exception.getError());
    }

    @Test
    void givenExistingAccountAccountNumber_whenFindAccount_thenReturnAccountDto() {
        AccountIdentity account = new FakeAccountIdentityImpl(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        List<AccountIdentity> accounts = List.of(account);

        FakeAccountDao fakeDao = new FakeAccountDao(accounts);
        FindAccountByAccountNumberUseCase findAccountByAccountNumberUseCase = new FindAccountByAccountNumberUseCase(fakeDao);

        AccountIdentity accountRetrieved = assertDoesNotThrow(() -> findAccountByAccountNumberUseCase.execute(account.getAccountNumber()));
        assertEquals(account, accountRetrieved);
        assertEquals(1, fakeDao.getFindByAccountNumberCounter());
        assertEquals(account.getAccountNumber(), fakeDao.getFindByAccountNumberArg());

    }


}