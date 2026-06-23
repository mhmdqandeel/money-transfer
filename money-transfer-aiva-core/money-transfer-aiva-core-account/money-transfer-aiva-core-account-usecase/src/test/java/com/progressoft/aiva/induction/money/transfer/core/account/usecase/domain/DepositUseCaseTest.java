package com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountUpdater;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DepositRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepositUseCaseTest {

    @Mock
    AccountDao dao;

    @Mock
    AccountIdentity account;

    @Mock
    AccountUpdater updater;

    @Mock
    AccountIdentity updatedAccount;

    @Mock
    AccountIdentity savedAccount;

    @InjectMocks
    DepositUseCase useCase;

    private static Stream<Arguments> getValidRequestsList() {
        return Stream.of(
                Arguments.of(BigDecimal.ONE, BigDecimal.ONE),
                Arguments.of(BigDecimal.valueOf(100), BigDecimal.valueOf(50))
        );
    }

    @ParameterizedTest
    @MethodSource(value = "getValidRequestsList")
    void givenDepositRequest_whenDepositAmount_thenReturnOutputEntity(BigDecimal balance, BigDecimal amount) {

        when(account.getBalance()).thenReturn(balance);
        when(dao.updater(account)).thenReturn(updater);
        when(updater.balance(any(BigDecimal.class))).thenReturn(updater);
        when(updater.update()).thenReturn(updatedAccount);
        when(dao.save(updatedAccount)).thenReturn(savedAccount);

        AccountIdentity actual = useCase.execute(new DepositRequest(account, amount));

        assertEquals(savedAccount, actual);
        verify(dao).updater(account);
        verify(updater).balance(balance.add(amount));
        verify(updater).update();
        verify(dao).save(updatedAccount);

    }

}