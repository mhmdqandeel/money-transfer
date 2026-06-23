package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.RevertedTransactionUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Direction;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListTransactionsUseCaseTest {

	@Mock
	TransactionDao transactionDao;

	@Mock
	RevertedTransactionUseCaseDomainFactory revertedTransactionUseCaseDomainFactory;

	@Mock
	FunctionalUseCase<List<TransactionIdentity>, List<TransactionDto>> getTransactionsWithRevertStatusUseCase;

	@Mock
	TransactionIdentity transaction1;

	@Mock
	TransactionIdentity transaction2;

	@InjectMocks
	ListTransactionsUseCase listTransactionsUseCase;

	@Test
	void givenValidRequest_whenExecute_thenReturnMappedPageResponse() {
		// Arrange
		Instant createdFrom = Instant.parse("2026-04-01T10:15:30Z");
		Instant createdTo = Instant.parse("2026-04-30T18:45:00Z");
		PageRequest<ListTransactionsRequest> request = new PageRequest<>(2, 25, new ListTransactionsRequest(createdFrom, createdTo));

		List<TransactionIdentity> transactions = List.of(transaction1, transaction2);
		Paged<TransactionIdentity> pagedTransactions = new Paged<>(
				transactions,
				new Paged.PageData(2, 25, 8L, 1)
		);

		List<TransactionDto> mappedTransactions = List.of(
				new TransactionDto("tx-1", "ACC-1", java.math.BigDecimal.TEN, "beneficiary-1", "IBAN", createdFrom, false),
				new TransactionDto("tx-2", "ACC-2", new java.math.BigDecimal("15.75"), "beneficiary-2", "MOBILE_NUMBER", createdTo, true)
		);

		when(transactionDao.findAll(Page.of(2, 25, Direction.ASC), createdFrom, createdTo)).thenReturn(pagedTransactions);
		when(revertedTransactionUseCaseDomainFactory.getTransactionsWithRevertStatusUseCase()).thenReturn(getTransactionsWithRevertStatusUseCase);
		when(getTransactionsWithRevertStatusUseCase.execute(transactions)).thenReturn(mappedTransactions);

		// Act
		PageResponse<TransactionDto> actual = listTransactionsUseCase.execute(request);

		// Assert
		assertEquals(mappedTransactions, actual.content());
		assertEquals(2, actual.page());
		assertEquals(25, actual.size());
		assertEquals(8L, actual.totalElements());
		assertEquals(1, actual.totalPages());

		verify(transactionDao).findAll(Page.of(2, 25, Direction.ASC), createdFrom, createdTo);
		verify(revertedTransactionUseCaseDomainFactory).getTransactionsWithRevertStatusUseCase();
		verify(getTransactionsWithRevertStatusUseCase).execute(transactions);
	}

	@Test
	void givenInvalidSizeAndNullDates_whenExecute_thenUseDefaultPagingAndDateBounds() {
		// Arrange
		PageRequest<ListTransactionsRequest> request = new PageRequest<>(3, 0, new ListTransactionsRequest(null, null));

		List<TransactionIdentity> transactions = List.of(transaction1);
		Paged<TransactionIdentity> pagedTransactions = new Paged<>(
				transactions,
				new Paged.PageData(3, 100, 1L, 1)
		);

		List<TransactionDto> mappedTransactions = List.of(
				new TransactionDto("tx-1", "ACC-1", java.math.BigDecimal.ONE, "beneficiary-1", "IBAN", Instant.EPOCH, false)
		);

		when(transactionDao.findAll(Page.of(3, 100, Direction.ASC), Instant.MIN, Instant.MAX)).thenReturn(pagedTransactions);
		when(revertedTransactionUseCaseDomainFactory.getTransactionsWithRevertStatusUseCase()).thenReturn(getTransactionsWithRevertStatusUseCase);
		when(getTransactionsWithRevertStatusUseCase.execute(transactions)).thenReturn(mappedTransactions);

		// Act
		PageResponse<TransactionDto> actual = listTransactionsUseCase.execute(request);

		// Assert
		assertEquals(mappedTransactions, actual.content());
		assertEquals(3, actual.page());
		assertEquals(100, actual.size());
		assertEquals(1L, actual.totalElements());
		assertEquals(1, actual.totalPages());

		verify(transactionDao).findAll(Page.of(3, 100, Direction.ASC), Instant.MIN, Instant.MAX);
		verify(revertedTransactionUseCaseDomainFactory).getTransactionsWithRevertStatusUseCase();
		verify(getTransactionsWithRevertStatusUseCase).execute(transactions);
	}

	@Test
	void givenOversizedSize_whenExecute_thenCapSizeAtHundred() {
		// Arrange
		Instant createdFrom = Instant.parse("2026-04-10T00:00:00Z");
		Instant createdTo = Instant.parse("2026-04-11T00:00:00Z");
		PageRequest<ListTransactionsRequest> request = new PageRequest<>(4, 101, new ListTransactionsRequest(createdFrom, createdTo));

		List<TransactionIdentity> transactions = List.of(transaction1, transaction2);
		Paged<TransactionIdentity> pagedTransactions = new Paged<>(
				transactions,
				new Paged.PageData(4, 100, 2L, 1)
		);

		List<TransactionDto> mappedTransactions = List.of(
				new TransactionDto("tx-1", "ACC-1", java.math.BigDecimal.TEN, "beneficiary-1", "IBAN", createdFrom, false),
				new TransactionDto("tx-2", "ACC-2", java.math.BigDecimal.ONE, "beneficiary-2", "MOBILE_NUMBER", createdTo, true)
		);

		when(transactionDao.findAll(Page.of(4, 100, Direction.ASC), createdFrom, createdTo)).thenReturn(pagedTransactions);
		when(revertedTransactionUseCaseDomainFactory.getTransactionsWithRevertStatusUseCase()).thenReturn(getTransactionsWithRevertStatusUseCase);
		when(getTransactionsWithRevertStatusUseCase.execute(transactions)).thenReturn(mappedTransactions);

		// Act
		PageResponse<TransactionDto> actual = listTransactionsUseCase.execute(request);

		// Assert
		assertEquals(mappedTransactions, actual.content());
		assertEquals(4, actual.page());
		assertEquals(100, actual.size());
		assertEquals(2L, actual.totalElements());
		assertEquals(1, actual.totalPages());

		verify(transactionDao).findAll(Page.of(4, 100, Direction.ASC), createdFrom, createdTo);
		verify(revertedTransactionUseCaseDomainFactory).getTransactionsWithRevertStatusUseCase();
		verify(getTransactionsWithRevertStatusUseCase).execute(transactions);
	}

	@Test
	void givenDaoFailure_whenExecute_thenPropagateExceptionAndSkipMapping() {
		// Arrange
		Instant createdFrom = Instant.parse("2026-04-01T00:00:00Z");
		Instant createdTo = Instant.parse("2026-04-02T00:00:00Z");
		PageRequest<ListTransactionsRequest> request = new PageRequest<>(1, 10, new ListTransactionsRequest(createdFrom, createdTo));

		IllegalStateException failure = new IllegalStateException("database unavailable");
		when(transactionDao.findAll(Page.of(1, 10, Direction.ASC), createdFrom, createdTo)).thenThrow(failure);

		// Act
		IllegalStateException actual = assertThrows(IllegalStateException.class, () -> listTransactionsUseCase.execute(request));

		// Assert
		assertSame(failure, actual);
		verify(transactionDao).findAll(Page.of(1, 10, Direction.ASC), createdFrom, createdTo);
		verifyNoInteractions(revertedTransactionUseCaseDomainFactory);
		verifyNoInteractions(getTransactionsWithRevertStatusUseCase);
	}
}