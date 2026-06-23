package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.validate.ValidEnum;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
public record MakeTransactionRequest(
        @NotBlank(message = "Debit account number shouldn't be blank")
        @NotNull(message = "Debit account number shouldn't be null")
        @Pattern(regexp = "\\d+", message = "Debit account number must contain digits only")
        String debitAccountNo,

        @NotNull(message = "Beneficiary value shouldn't be null")
        String beneficiaryValue,

//        @ValidBeneficiaryType //TODO
        @ValidEnum(enumClass = BeneficiaryType.class) //TODO
        String beneficiaryType,

        @Positive(message = "Amount must be greater than zero")
        BigDecimal amount
) {
}
