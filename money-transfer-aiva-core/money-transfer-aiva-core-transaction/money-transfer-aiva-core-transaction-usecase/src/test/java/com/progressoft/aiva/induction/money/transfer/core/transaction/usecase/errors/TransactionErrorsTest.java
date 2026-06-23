package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.errors;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionErrorsTest {

	@Test
	void givenTransactionNotFound_whenRetrieved_thenHasCorrectCodeAndMessage() {
		TransactionErrors error = TransactionErrors.TRANSACTION_NOT_FOUND;

		assertEquals("MT-TRANS-UCASE-1000", error.getCode());
		assertEquals("The transaction not founded", error.getMessage());
	}

	@Test
	void givenTransactionErrors_whenRetrieved_thenAllCodesAreUnique() {
		long uniqueCodeCount = java.util.Arrays.stream(TransactionErrors.values())
				.map(TransactionErrors::getCode)
				.distinct()
				.count();

		assertEquals(TransactionErrors.values().length, uniqueCodeCount, "All error codes should be unique");
	}

}