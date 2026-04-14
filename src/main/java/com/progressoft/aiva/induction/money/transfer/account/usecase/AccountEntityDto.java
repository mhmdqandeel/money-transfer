package com.progressoft.aiva.induction.money.transfer.account.usecase;

import java.math.BigDecimal;

public record AccountEntityDto(String accountNumber, BigDecimal balance, String currency) {
}
