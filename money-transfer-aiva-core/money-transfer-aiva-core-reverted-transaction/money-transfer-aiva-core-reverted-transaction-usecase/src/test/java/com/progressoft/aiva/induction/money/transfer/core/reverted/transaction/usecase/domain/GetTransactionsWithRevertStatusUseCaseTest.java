package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetTransactionsWithRevertStatusUseCaseTest {

	@Mock
	RevertedTransactionDao revertedTransactionDao;

	@Mock
	TransactionIdentity transaction1;

	@Mock
	TransactionIdentity transaction2;

	@Mock
	AccountIdentity debitAccount1;

	@Mock
	AccountIdentity debitAccount2;

	@InjectMocks
	GetTransactionsWithRevertStatusUseCase getTransactionsWithRevertStatusUseCase;

	@Test
	void givenTransactionIdentities_whenExecute_thenReturnTransactionDtosWithRevertFlagsAndPreservedFields() {
		// Arrange
		String uuid1 = "tx-1";
		String uuid2 = "tx-2";

		when(transaction1.getUuid()).thenReturn(uuid1);
		when(transaction2.getUuid()).thenReturn(uuid2);

		when(revertedTransactionDao.isExists(uuid1)).thenReturn(true);
		when(revertedTransactionDao.isExists(uuid2)).thenReturn(false);

		when(transaction1.getDebitAccount()).thenReturn(debitAccount1);
		when(transaction2.getDebitAccount()).thenReturn(debitAccount2);

		when(debitAccount1.getAccountNumber()).thenReturn("ACC1");
		when(debitAccount2.getAccountNumber()).thenReturn("ACC2");

		when(transaction1.getAmount()).thenReturn(BigDecimal.TEN);
		when(transaction2.getAmount()).thenReturn(new BigDecimal("5.5"));

		when(transaction1.getBeneficiaryValue()).thenReturn("benef1");
		when(transaction2.getBeneficiaryValue()).thenReturn("benef2");

		when(transaction1.getBeneficiaryType()).thenReturn(BeneficiaryType.MOBILE_NUMBER);
		when(transaction2.getBeneficiaryType()).thenReturn(BeneficiaryType.IBAN);

		Instant now = Instant.now();
		when(transaction1.getCreatedAt()).thenReturn(now);
		when(transaction2.getCreatedAt()).thenReturn(now.plusSeconds(10));

		List<TransactionIdentity> request = List.of(transaction1, transaction2);

		// Act
		List<TransactionDto> result = getTransactionsWithRevertStatusUseCase.execute(request);

		// Assert
		assertEquals(2, result.size());

		TransactionDto dto1 = result.get(0);
		assertEquals(uuid1, dto1.uuid());
		assertEquals("ACC1", dto1.debitAccountNo());
		assertEquals(BigDecimal.TEN, dto1.amount());
		assertEquals("benef1", dto1.beneficiaryValue());
		assertEquals("MOBILE_NUMBER", dto1.beneficiaryType());
		assertEquals(now, dto1.createdAt());
		assertTrue(dto1.isReverted());

		TransactionDto dto2 = result.get(1);
		assertEquals(uuid2, dto2.uuid());
		assertEquals("ACC2", dto2.debitAccountNo());
		assertEquals(new BigDecimal("5.5"), dto2.amount());
		assertEquals("benef2", dto2.beneficiaryValue());
		assertEquals("IBAN", dto2.beneficiaryType());
		assertEquals(now.plusSeconds(10), dto2.createdAt());
		assertFalse(dto2.isReverted());

		// verify important interactions
		verify(revertedTransactionDao).isExists(uuid1);
		verify(revertedTransactionDao).isExists(uuid2);
		verify(transaction1).getDebitAccount();
		verify(transaction2).getDebitAccount();
		verify(debitAccount1).getAccountNumber();
		verify(debitAccount2).getAccountNumber();
	}
}