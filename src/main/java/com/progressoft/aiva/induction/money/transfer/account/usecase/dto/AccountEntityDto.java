package com.progressoft.aiva.induction.money.transfer.account.usecase.dto;

import java.math.BigDecimal;

public record AccountEntityDto(
        String accountNumber,
        BigDecimal balance,
        String currency
) {
}
