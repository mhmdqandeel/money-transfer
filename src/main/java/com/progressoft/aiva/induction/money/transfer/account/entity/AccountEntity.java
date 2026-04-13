package com.progressoft.aiva.induction.money.transfer.account.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author By **Saif Al-Naimat**
 * @at **10:54, Monday, 4/13/26**
 */
@Data
public class AccountEntity {
    private final String uuid;
    private final String accountNumber;
    private final BigDecimal balance;
    private final String currency;
}
