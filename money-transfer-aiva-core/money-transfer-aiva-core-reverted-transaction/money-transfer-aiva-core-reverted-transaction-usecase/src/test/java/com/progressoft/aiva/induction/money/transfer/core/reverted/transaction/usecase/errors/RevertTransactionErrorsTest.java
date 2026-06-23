package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.errors;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RevertTransactionErrorsTest {

	@Test
	void givenRevertTransactionAlreadyExist_whenRetrieved_thenHasCorrectCodeAndMessage() {
		RevertTransactionErrors error = RevertTransactionErrors.REVERT_TRANSACTION_ALREADY_EXIST;

		assertEquals("MT-REVTRANS-UCASE-1000", error.getCode());
		assertEquals("The Revert transaction already exits", error.getMessage());
	}

	@Test
	void givenRevertTransactionErrors_whenRetrieved_thenAllCodesAreUnique() {
		long uniqueCodeCount = java.util.Arrays.stream(RevertTransactionErrors.values())
				.map(RevertTransactionErrors::getCode)
				.distinct()
				.count();

		assertEquals(RevertTransactionErrors.values().length, uniqueCodeCount, "All error codes should be unique");
	}

}