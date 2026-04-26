package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:17, Sunday, 4/19/26**
 */
@Getter
@AllArgsConstructor
public enum TransactionErrors implements ErrorMessage {
    // Beneficiary errors
    FORMAT_ALIAS_LENGTH_INVALID("MT-TRNS-FUNC-1000", "Alias length should be between %s and %s"),
    ALIAS_MUST_BE_UPPER_CASE("MT-TRNS-FUNC-2000", "Alias must be in upper case"),
    ALIAS_MUST_START_WITH_LETTER("MT-TRNS-FUNC-3000", "Alias must start with letter"),
    ALIAS_MUST_BE_ALPHANUMERIC("MT-TRNS-FUNC-4000", "Alias must only contain letters and numbers"),
    INVALID_IBAN("MT-TRNS-FUNC-5000", "Invalid IBAN"),
    NOT_JORDANIAN_IBAN("MT-TRNS-FUNC-6000", "Not a Jordanian IBAN"),
    NOT_JORDANIAN_MOBILE_NUMBER("MT-TRNS-FUNC-7000", "Invalid Jordanian number"),

    // Amount errors
    INVALID_AMOUNT("MT-TRNS-FUNC-8000", "Invalid amount value");

    private final String code;
    private final String message;
}
