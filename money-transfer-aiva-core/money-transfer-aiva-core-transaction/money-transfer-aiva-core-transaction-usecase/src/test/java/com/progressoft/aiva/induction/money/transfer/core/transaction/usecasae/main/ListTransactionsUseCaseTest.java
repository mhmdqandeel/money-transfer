package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.main;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.response.TransactionDto;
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
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
class ListTransactionsUseCaseTest {

    private FakeTransactionDao dao;
    private ListTransactionsUseCase useCase;

    @BeforeEach
    void setup() {
        dao = new FakeTransactionDao(new ArrayList<>());
        useCase = new ListTransactionsUseCase(dao);
    }


    @ParameterizedTest
    @MethodSource("provideValidTimeRanges")
    void givenValidTimeRanges_whenExecute_thenDontThrow(Instant from, Instant to) {
        ListTransactionsRequest request = new ListTransactionsRequest(from, to);
        var pagedRequest = new PageRequest<>(0, 10, request);

        assertDoesNotThrow(() -> useCase.execute(pagedRequest));
    }

    @Test
    void givenValidRequest_whenExecute_thenDelegateToDAOAndReturnMappedResponse() {
        List<TransactionEntity> expectedData = provideTransactionEntityList()
                .stream()
                .sorted(Comparator.comparing(TransactionEntity::getCreatedAt))
                .toList();

        dao = new FakeTransactionDao(expectedData);
        useCase = new ListTransactionsUseCase(dao);

        ListTransactionsRequest request = new ListTransactionsRequest(null, null);
        var pagedRequest = new PageRequest<>(0, 10, request);

        PageResponse<TransactionDto> result = useCase.execute(pagedRequest);

        // Verify the use case correctly delegates to the DAO
        assertEquals(1, dao.getFindAllWithPageAndFilterCounter());

        // Verify the use case returns the correct page metadata
        assertEquals(0, result.page());
        assertEquals(10, result.size());
        assertEquals(expectedData.size(), result.totalElements());

        // Verify the objects are correctly mapped to DTOs
        assertEquals(expectedData.size(), result.content().size());
        for (int i = 0; i < expectedData.size(); i++) {
            TransactionEntity entity = expectedData.get(i);
            TransactionDto dto = result.content().get(i);

            assertEquals(entity.getDebitAccount().getAccountNumber(), dto.debitAccountNo());
            assertEquals(entity.getAmount(), dto.amount());
            assertEquals(entity.getBeneficiaryType().toString(), dto.beneficiaryType());
            assertEquals(entity.getBeneficiaryValue(), dto.beneficiaryValue());
            assertEquals(entity.getCreatedAt(), dto.createdAt());
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 101})
    void givenInvalidPageSize_whenExecute_thenPageSizeDefaultsTo100(int invalidSize) {
        ListTransactionsRequest request = new ListTransactionsRequest(null, null);
        var pagedRequest = new PageRequest<>(0, invalidSize, request);

        PageResponse<TransactionDto> response = assertDoesNotThrow(() -> useCase.execute(pagedRequest));
        assertEquals(100, response.size());
    }

    @Test
    void givenValidPageSize_whenExecute_thenReturnTheRequestedPageSize() {
        ListTransactionsRequest request = new ListTransactionsRequest(null, null);
        int size = 10;
        var pagedRequest = new PageRequest<>(0, size, request);

        PageResponse<TransactionDto> response = assertDoesNotThrow(() -> useCase.execute(pagedRequest));
        assertEquals(size, response.size());
    }

    @Test
    void givenNUllCreatedFrom_whenExecute_thenDoesntThrow() {
        ListTransactionsRequest request = new ListTransactionsRequest(null, Instant.now().plus(100, ChronoUnit.MINUTES));
        var pagedRequest = new PageRequest<>(0, 10, request);

        assertDoesNotThrow(() -> useCase.execute(pagedRequest));
    }

    @Test
    void givenNUllCreatedTo_whenExecute_thenDoesntThrow() {
        ListTransactionsRequest request = new ListTransactionsRequest(Instant.now(), null);
        var pagedRequest = new PageRequest<>(0, 10, request);

        assertDoesNotThrow(() -> useCase.execute(pagedRequest));
    }

    private static Stream<Arguments> provideValidTimeRanges() {
        return Stream.of(
                Arguments.of(Instant.MIN, Instant.MAX),
                Arguments.of(null, Instant.now()),
                Arguments.of(Instant.MIN, null),
                Arguments.of(null, null)
        );
    }

    private List<TransactionEntity> provideTransactionEntityList() {
        Instant now = Instant.now();

        AccountEntity account1 = new AccountEntity(
                "ACC1",
                "123456789",
                BigDecimal.valueOf(1000),
                "JOD",
                now
        );

        AccountEntity account2 = new AccountEntity(
                "ACC2",
                "987654321",
                BigDecimal.valueOf(2000),
                "JOD",
                now
        );

        TransactionEntity transaction1 = new TransactionEntity(
                "A1",
                account1,
                BigDecimal.TEN,
                BeneficiaryType.ALIAS,
                "RASHED",
                now
        );

        TransactionEntity transaction2 = new TransactionEntity(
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