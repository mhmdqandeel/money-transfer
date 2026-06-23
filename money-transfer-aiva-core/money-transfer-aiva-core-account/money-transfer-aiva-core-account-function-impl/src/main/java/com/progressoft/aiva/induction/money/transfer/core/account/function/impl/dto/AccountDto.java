package com.progressoft.aiva.induction.money.transfer.core.account.function.impl.dto;

import java.math.BigDecimal;

public record AccountDto (String accountNumber,
                          BigDecimal balance,
                          String currency){
}
