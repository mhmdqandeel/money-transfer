package com.progressoft.aiva.induction.money.transfer.core.account.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.errors.AccountErrors;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.fakes.FakeAccountDao;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.NotAcceptableException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DeductAmountUseCaseTest {

    private static Stream<Arguments> getValidRequestsList() {
        return Stream.of(

                Arguments.of(
                        new FakeAccountIdentityImpl("1",
                                "123",
                                BigDecimal.ONE,
                                "JOD",
                                Instant.now()),
                        BigDecimal.ONE),
                Arguments.of(
                        new FakeAccountIdentityImpl("2",
                                "124",
                                BigDecimal.valueOf(100),
                                "JOD",
                                Instant.now()),
                        BigDecimal.valueOf(50))

        );
    }

    private static Stream<Arguments> getInsufficientBalanceRequestsList() {
        return Stream.of(
                Arguments.of(
                        new FakeAccountIdentityImpl("1",
                                "123",
                                BigDecimal.ONE,
                                "JOD",
                                Instant.now()),
                        BigDecimal.TWO),
                Arguments.of(
                        new FakeAccountIdentityImpl("2",
                                "124",
                                BigDecimal.ONE,
                                "JOD",
                                Instant.now()),
                        BigDecimal.valueOf(50))

        );
    }

    @ParameterizedTest
    @MethodSource(value = "getInsufficientBalanceRequestsList")
    void givenAccountWithInsufficientBalance_whenDeductAmount_thenThrowException(AccountIdentity entity, BigDecimal amount) {

        FakeAccountDao dao = new FakeAccountDao();

        DeductAmountUseCase useCase = new DeductAmountUseCase(dao);

        NotAcceptableException exception = assertThrows(NotAcceptableException.class, () -> useCase.execute(new DeductAmountRequest(entity, amount)));

        assertEquals(AccountErrors.INSUFFICIENT_FUNDS, exception.getError());

    }

    @ParameterizedTest
    @MethodSource(value = "getValidRequestsList")
    void givenDeductionRequest_whenDeductAmount_thenReturnOutputEntity(AccountIdentity entity, BigDecimal amount) {

        FakeAccountDao dao = new FakeAccountDao();

        DeductAmountUseCase useCase = new DeductAmountUseCase(dao);

        FakeAccountIdentityImpl expected = new FakeAccountIdentityImpl(
                entity.getUuid(),
                entity.getAccountNumber(),
                entity.getBalance().subtract(amount),
                entity.getCurrency(),
                entity.getCreatedAt()
        );

        AccountIdentity actual = useCase.execute(new DeductAmountRequest(entity, amount));

        assertEquals(expected, actual);

    }

    @Test
    void givenFakeCheckAccountBalance_whenCheckAccount_thenCheckFunctionCall() {

        FakeAccountDao dao = new FakeAccountDao();

        DeductAmountUseCase useCase = new DeductAmountUseCase(dao);

        FakeAccountIdentityImpl account = new FakeAccountIdentityImpl(
                "1",
                "123",
                BigDecimal.ONE,
                "JOD",
                Instant.now()
        );

        BigDecimal amount = BigDecimal.valueOf(0);

        DeductAmountRequest deductBalanceRequest = new DeductAmountRequest(
                account,
                amount
        );

        useCase.execute(deductBalanceRequest);

    }

}