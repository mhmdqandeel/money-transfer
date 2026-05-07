package com.progressoft.aiva.induction.money.transfer.core.account.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.fakes.FakeAccountDao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

class ListAccountUseCaseTest {

    @Test
    void givenDaoWithAccountList_whenList_thenReturnAccountDtoList() {
        List<AccountIdentity> expectedAccounts = List.of(
                new FakeAccountIdentityImpl("1", "123", BigDecimal.ONE, "JOD", Instant.now()),
                new FakeAccountIdentityImpl("2", "123", BigDecimal.ONE, "JOD", Instant.now()),
                new FakeAccountIdentityImpl("3", "123", BigDecimal.ONE, "JOD", Instant.now())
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
