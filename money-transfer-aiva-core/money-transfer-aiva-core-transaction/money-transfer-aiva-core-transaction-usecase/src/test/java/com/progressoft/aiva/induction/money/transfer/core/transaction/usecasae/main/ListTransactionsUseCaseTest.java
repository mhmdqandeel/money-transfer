package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.main;

import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.fake.FakeTransactionIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes.FakeTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main.ListTransactionsUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
class ListTransactionsUseCaseTest {

    private FakeTransactionDao fakeTransactionDao;
    private ListTransactionsUseCase listTransactionsUseCase;

    @BeforeEach
    void setup() {
        fakeTransactionDao = new FakeTransactionDao(new ArrayList<>());
        listTransactionsUseCase = new ListTransactionsUseCase(fakeTransactionDao);
    }

    @ParameterizedTest
    @MethodSource("provideValidTimeRanges")
    void givenValidTimeRanges_whenExecute_thenDoesNotThrow(Instant from, Instant to) {
        ListTransactionsRequest request = new ListTransactionsRequest(from, to);
        var pagedRequest = new PageRequest<>(0, 10, request);

        assertDoesNotThrow(() -> listTransactionsUseCase.execute(pagedRequest));
    }

    @Test
    void givenValidRequest_whenExecute_thenDelegateToDAOAndReturnMappedResponse() {
        List<TransactionIdentity> expectedData = provideTransactionIdentityList();

        fakeTransactionDao = new FakeTransactionDao(expectedData);
        listTransactionsUseCase = new ListTransactionsUseCase(fakeTransactionDao);

        ListTransactionsRequest request = new ListTransactionsRequest(null, null);
        var pagedRequest = new PageRequest<>(0, 10, request);

        PageResponse<TransactionDto> result = listTransactionsUseCase.execute(pagedRequest);

        // Verify the use case correctly delegates to the DAO
        assertEquals(1, fakeTransactionDao.getFindAllWithPageAndFilterCounter());

        // Verify the use case returns the correct page metadata
        assertEquals(0, result.page());
        assertEquals(10, result.size());
        assertEquals(expectedData.size(), result.totalElements());

        // Verify the objects are correctly mapped to DTOs
        List<TransactionDto> expectedDtos = expectedData.stream()
                .map(entity -> new TransactionDto(
                        entity.getUuid(),
                        entity.getDebitAccount().getAccountNumber(),
                        entity.getAmount(),
                        entity.getBeneficiaryValue(),
                        entity.getBeneficiaryType().name(),
                        entity.getCreatedAt()
                ))
                .toList();
        assertEquals(expectedDtos, result.content());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 101})
    void givenInvalidPageSize_whenExecute_thenPageSizeDefaultsTo100(int invalidSize) {
        ListTransactionsRequest request = new ListTransactionsRequest(null, null);
        var pagedRequest = new PageRequest<>(0, invalidSize, request);

        PageResponse<TransactionDto> response = listTransactionsUseCase.execute(pagedRequest);
        assertEquals(100, response.size());
    }

    @Test
    void givenValidPageSize_whenExecute_thenReturnTheRequestedPageSize() {
        ListTransactionsRequest request = new ListTransactionsRequest(null, null);
        int size = 10;
        var pagedRequest = new PageRequest<>(0, size, request);

        PageResponse<TransactionDto> response = listTransactionsUseCase.execute(pagedRequest);
        assertEquals(size, response.size());
    }

    @Test
    void givenEmptyTransactions_whenExecute_thenReturnEmptyResponse() {
        ListTransactionsRequest request = new ListTransactionsRequest(null, null);
        var pagedRequest = new PageRequest<>(0, 10, request);

        PageResponse<TransactionDto> result = listTransactionsUseCase.execute(pagedRequest);

        assertEquals(0, result.page());
        assertEquals(10, result.size());
        assertEquals(0, result.totalElements());
        assertTrue(result.content().isEmpty());
    }

    @Test
    void givenFromAfterTo_whenExecute_thenReturnEmptyResponse() {
        List<TransactionIdentity> transactions = provideTransactionIdentityList();
        fakeTransactionDao = new FakeTransactionDao(transactions);
        listTransactionsUseCase = new ListTransactionsUseCase(fakeTransactionDao);

        Instant from = Instant.now().plusSeconds(100);
        Instant to = Instant.now().plusSeconds(50);
        ListTransactionsRequest request = new ListTransactionsRequest(from, to);
        var pagedRequest = new PageRequest<>(0, 10, request);

        PageResponse<TransactionDto> result = listTransactionsUseCase.execute(pagedRequest);

        assertEquals(0, result.totalElements());
        assertTrue(result.content().isEmpty());
    }

    @Test
    void givenNullCreatedFromAndTo_whenExecute_thenDAOReceivesInstantMinAndMax() {
        fakeTransactionDao = new FakeTransactionDao(new ArrayList<>());
        listTransactionsUseCase = new ListTransactionsUseCase(fakeTransactionDao);

        ListTransactionsRequest request = new ListTransactionsRequest(null, null);
        var pagedRequest = new PageRequest<>(0, 10, request);

        listTransactionsUseCase.execute(pagedRequest);

        // Verify that the DAO received Instant.MIN and Instant.MAX instead of nulls
        assertEquals(Instant.MIN, fakeTransactionDao.getCreatedFrom());
        assertEquals(Instant.MAX, fakeTransactionDao.getCreatedTo());
    }

    private static Stream<Arguments> provideValidTimeRanges() {
        return Stream.of(
                Arguments.of(Instant.MIN, Instant.MAX),
                Arguments.of(null, Instant.now()),
                Arguments.of(Instant.MIN, null),
                Arguments.of(null, null)
        );
    }

    private List<TransactionIdentity> provideTransactionIdentityList() {
        Instant now = Instant.now();

        FakeAccountIdentityImpl account1 = new FakeAccountIdentityImpl(
                "ACC1",
                "123456789",
                BigDecimal.valueOf(1000),
                "JOD",
                now
        );

        FakeAccountIdentityImpl account2 = new FakeAccountIdentityImpl(
                "ACC2",
                "987654321",
                BigDecimal.valueOf(2000),
                "JOD",
                now
        );

        TransactionIdentity transaction1 = new FakeTransactionIdentityImpl(
                "A1",
                account1,
                BigDecimal.TEN,
                BeneficiaryType.ALIAS,
                "RASHED",
                now
        );

        TransactionIdentity transaction2 = new FakeTransactionIdentityImpl(
                "A2",
                account2,
                BigDecimal.valueOf(50),
                BeneficiaryType.ALIAS,
                "AHMAD",
                now
        );

        return List.of(transaction1, transaction2);
    }
}