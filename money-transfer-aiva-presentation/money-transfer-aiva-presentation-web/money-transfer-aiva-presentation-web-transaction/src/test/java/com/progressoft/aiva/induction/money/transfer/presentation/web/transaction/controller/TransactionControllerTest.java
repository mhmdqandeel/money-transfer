package com.progressoft.aiva.induction.money.transfer.presentation.web.transaction.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.RevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.presentation.web.transaction.controller.response.MakeTransactionResponse;
import com.progressoft.aiva.induction.money.transfer.presentation.web.transaction.controller.response.RevertTransactionResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class TransactionControllerTest {

	@Mock
	TransactionUseCaseFactory transactionUseCaseFactory;

	@Mock
	FunctionalUseCase<MakeTransactionRequest, String> makeTransactionUseCase;

	@Mock
	FunctionalUseCase<PageRequest<ListTransactionsRequest>, PageResponse<TransactionDto>> listTransactionsUseCase;

	@Mock
	FunctionalUseCase<RevertTransactionRequest, String> revertTransactionUseCase;

	@InjectMocks
	TransactionController transactionController;

	@Test
	void givenMakeTransactionRequest_whenMakeTransaction_thenReturnCreatedResponseWithTransactionUuid() {
		// Arrange
		MakeTransactionRequest request = new MakeTransactionRequest(
				"1234567890",
				"0987654321",
				"ACCOUNT",
				BigDecimal.TEN
		);

		String expectedTransactionUuid = "txn-uuid-123456";

		when(transactionUseCaseFactory.makeTransactionUseCase()).thenReturn(makeTransactionUseCase);
		when(makeTransactionUseCase.execute(request)).thenReturn(expectedTransactionUuid);

		// Act
		ResponseEntity<MakeTransactionResponse> actual = transactionController.makeTransactionUseCase(request);

		// Assert
		assertNotNull(actual);
		assertEquals(HttpStatus.CREATED, actual.getStatusCode());
		assertEquals(expectedTransactionUuid, actual.getBody().transactionUuid());

		verify(transactionUseCaseFactory).makeTransactionUseCase();
		verify(makeTransactionUseCase).execute(request);
	}

    @Test
    void givenListTransactionsRequest_whenTransactionsList_thenReturnOkResponseWithPagedTransactions() {
        // Arrange
        Instant createdFrom = Instant.now().minusSeconds(86400);
        Instant createdTo = Instant.now();
        int page = 0;
        int size = 10;

        List<TransactionDto> expectedTransactions = List.of(
                new TransactionDto(
                        "txn-uuid-1",
                        "1234567890",
                        BigDecimal.TEN,
                        "0987654321",
                        "ACCOUNT",
                        createdFrom.plusSeconds(3600),
                        false
                ),
                new TransactionDto(
                        "txn-uuid-2",
                        "1111111111",
                        BigDecimal.ONE,
                        "2222222222",
                        "ACCOUNT",
                        createdFrom.plusSeconds(7200),
                        false
                )
        );

        PageResponse<TransactionDto> expectedPageResponse = new PageResponse<>(
                expectedTransactions,
                page,
                size,
                2L,
                1
        );

        when(transactionUseCaseFactory.listTransactionsUseCase())
                .thenReturn(listTransactionsUseCase);

        when(listTransactionsUseCase.execute(any()))
                .thenReturn(expectedPageResponse);

        // Act
        ResponseEntity<PageResponse<TransactionDto>> actual =
                transactionController.transactionsList(
                        size,
                        page,
                        Optional.of(createdFrom),
                        Optional.of(createdTo)
                );

        // Assert
        assertNotNull(actual);
        assertEquals(HttpStatus.OK, actual.getStatusCode());
        assertEquals(expectedPageResponse, actual.getBody());
        assertEquals(2, actual.getBody().content().size());
        assertEquals(page, actual.getBody().page());
        assertEquals(size, actual.getBody().size());

        verify(transactionUseCaseFactory).listTransactionsUseCase();

        verify(listTransactionsUseCase).execute(argThat(request ->
                request.getPage() == page &&
                        request.getSize() == size
        ));
    }

	@Test
	void givenRevertTransactionRequest_whenRevertTransaction_thenReturnOkResponseWithRevertedTransactionId() {
		// Arrange
		RevertTransactionRequest request = new RevertTransactionRequest("txn-uuid-123456", "Revert transaction reason");

		String expectedRevertedTransactionUuid = "reverted-txn-uuid-789012";

		when(transactionUseCaseFactory.revertTransactionUseCase()).thenReturn(revertTransactionUseCase);
		when(revertTransactionUseCase.execute(request)).thenReturn(expectedRevertedTransactionUuid);

		// Act
		ResponseEntity<RevertTransactionResponse> actual = transactionController.revertTransaction(request);

		// Assert
		assertNotNull(actual);
		assertEquals(HttpStatus.OK, actual.getStatusCode());
		assertEquals(expectedRevertedTransactionUuid, actual.getBody().revertTransactionId());

		verify(transactionUseCaseFactory).revertTransactionUseCase();
		verify(revertTransactionUseCase).execute(request);
	}
}


