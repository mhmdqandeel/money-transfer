package com.progressoft.aiva.induction.money.transfer.account.usecase;

import com.progressoft.aiva.induction.money.transfer.account.entity.AccountEntity;
import com.progressoft.aiva.induction.money.transfer.account.function.fakes.FakeAccountDao;
import com.progressoft.aiva.induction.money.transfer.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.account.usecase.main.ListAccountUseCase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

class ListAccountUseCaseTest {

    @Test
    void givenDaoWithAccountList_whenList_thenReturnAccountDtoList() {
        List<AccountEntity> expectedAccounts = List.of(
                new AccountEntity("1", "123", BigDecimal.ONE, "JOD", Instant.now()),
                new AccountEntity("2", "123", BigDecimal.ONE, "JOD", Instant.now()),
                new AccountEntity("3", "123", BigDecimal.ONE, "JOD", Instant.now())
        );

        List<AccountEntityDto> expectedDtos = expectedAccounts.stream()
                .map(account -> new AccountEntityDto(account.getAccountNumber(), account.getBalance(), account.getCurrency()))
                .toList();

        FakeAccountDao accountDao = new FakeAccountDao(expectedAccounts);
        ListAccountUseCase listAccountUseCase = new ListAccountUseCase(accountDao);

        List<AccountEntityDto> accountsDtos = listAccountUseCase.execute();
        Assertions.assertEquals(expectedDtos, accountsDtos);

    }

}
