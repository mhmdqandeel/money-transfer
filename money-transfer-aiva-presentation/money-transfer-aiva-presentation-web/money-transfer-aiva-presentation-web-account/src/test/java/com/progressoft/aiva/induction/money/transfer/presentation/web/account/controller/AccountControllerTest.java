package com.progressoft.aiva.induction.money.transfer.presentation.web.account.controller;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.AccountUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.SupplierUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountControllerTest {

	@Mock
	AccountUseCaseFactory accountUseCaseFactory;

	@Mock
	SupplierUseCase<List<AccountEntityDto>> listAccountUseCase;

	@InjectMocks
	AccountController accountController;

	@Test
	void givenAccountsUseCase_whenAccountsList_thenReturnOkResponseWithAccounts() {
		// Arrange
		List<AccountEntityDto> expectedAccounts = List.of(
				new AccountEntityDto("1234567890", BigDecimal.TEN, "JOD"),
				new AccountEntityDto("0987654321", BigDecimal.ONE, "USD")
		);

		when(accountUseCaseFactory.listAccountUseCase()).thenReturn(listAccountUseCase);
		when(listAccountUseCase.execute()).thenReturn(expectedAccounts);

		// Act
		ResponseEntity<List<AccountEntityDto>> actual = accountController.accountsList();

		// Assert
		assertNotNull(actual);
		assertEquals(HttpStatus.OK, actual.getStatusCode());
		assertEquals(expectedAccounts, actual.getBody());

		verify(accountUseCaseFactory).listAccountUseCase();
		verify(listAccountUseCase).execute();
	}

}