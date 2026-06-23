package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.in.memory;

import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.entity.RevertedTransaction;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class RevertedTransactionCreatorImplTest {

	@Mock
    Transaction transactionIdentity;

	@Test
	void givenRevertedTransactionAttributes_whenCreate_thenReturnRevertedTransaction() {
		String reason = "manual revert";

		RevertedTransaction revertedTransaction = (RevertedTransaction) new RevertedTransactionCreatorImpl()
				.transactionIdentity(transactionIdentity)
				.reason(reason)
				.create();

		assertAll(
				() -> assertNotNull(revertedTransaction.getUuid()),
				() -> assertNotNull(revertedTransaction.getCreatedAt()),
				() -> assertSame(transactionIdentity, revertedTransaction.getTransactionIdentity()),
				() -> assertEquals(reason, revertedTransaction.getReason())
		);
	}

	@Test
	void givenCreatorWithoutAttributes_whenCreate_thenReturnRevertedTransactionWithGeneratedIdentity() {
		RevertedTransaction revertedTransaction = (RevertedTransaction) new RevertedTransactionCreatorImpl()
				.create();

		assertAll(
				() -> assertNotNull(revertedTransaction.getUuid()),
				() -> assertNotNull(revertedTransaction.getCreatedAt()),
				() -> assertNull(revertedTransaction.getTransactionIdentity()),
				() -> assertNull(revertedTransaction.getReason())
		);
	}

}