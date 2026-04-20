package com.progressoft.aiva.induction.money.transfer.account.usecase;

import com.progressoft.aiva.induction.money.transfer.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.account.errors.AccountErrors;
import com.progressoft.aiva.induction.money.transfer.account.function.fakes.FakeAccountDao;
import com.progressoft.aiva.induction.money.transfer.account.usecase.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.shared.exception.NotAcceptableException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class FindAccountUseCaseTest {

    @Test
    void givenNonExistingAccountsAccountNumber_whenFindAccount_thenThrowException() {
        AccountDao dao = new FakeAccountDao();
        FindAccountUseCase findAccountUseCase = new FindAccountUseCase(dao);
        NotAcceptableException exception = assertThrows
                (NotAcceptableException.class, () -> findAccountUseCase.findAccountByAccountNumber("123"));

        assertEquals(AccountErrors.ACCOUNT_NOT_FOUND, exception.getError());

    }

    @Test
    void givenExistingAccountAccountNumber_whenFindAccount_thenReturnAccountDto() {
        AccountEntity account = new AccountEntity(
                UUID.randomUUID().toString(),
                "112233445566",
                BigDecimal.TEN,
                "JOD",
                Instant.now()
        );

        List<AccountEntity> accounts = List.of(account);

        AccountDao dao = new FakeAccountDao(accounts);
        FindAccountUseCase findAccountUseCase = new FindAccountUseCase(dao);

        AccountEntityDto accountRetrieved = assertDoesNotThrow(() -> findAccountUseCase.findAccountByAccountNumber("112233445566"));


        AccountEntityDto expected = new AccountEntityDto(
                account.getAccountNumber(),
                account.getBalance(),
                account.getCurrency()
        );


        assertEquals(expected, accountRetrieved);

    }


}