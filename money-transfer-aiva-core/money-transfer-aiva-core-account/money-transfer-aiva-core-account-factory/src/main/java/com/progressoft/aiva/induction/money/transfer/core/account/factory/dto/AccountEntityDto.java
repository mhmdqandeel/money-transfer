package com.progressoft.aiva.induction.money.transfer.core.account.factory.dto;

import java.math.BigDecimal;

public record AccountEntityDto(
        String accountNumber,
        BigDecimal balance,
        String currency
) {
}
