package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.InvalidConfigurationException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors.TransactionErrors;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DefaultAliasBeneficiaryValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"AAA", "D123", "W4WW"})
    void givenInvalidLengthAlias_whenValidate_thenThrowException(String alias) {
        int minLength = 5;
        int maxLength = 20;
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(minLength, maxLength);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        DefaultErrorMessage expected = DefaultErrorMessage.of(
                TransactionErrors.FORMAT_ALIAS_LENGTH_INVALID.getCode(),
                String.format(TransactionErrors.FORMAT_ALIAS_LENGTH_INVALID.getMessage(), minLength, maxLength));
        assertEquals(expected, exception.getError());
    }

    @ParameterizedTest
    @MethodSource("provideAliasWithDynamicRange")
    void givenInvalidLengthAliasWithDynamicRange_whenValidate_thenThrowExceptionWithDynamicMessage(String alias, int minLength, int maxLength) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(minLength, maxLength);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        DefaultErrorMessage expected = DefaultErrorMessage.of(
                TransactionErrors.FORMAT_ALIAS_LENGTH_INVALID.getCode(),
                String.format(TransactionErrors.FORMAT_ALIAS_LENGTH_INVALID.getMessage(), minLength, maxLength));

        assertEquals(expected, exception.getError());
    }

    private static Stream<Arguments> provideAliasWithDynamicRange() {
        return Stream.of(
                Arguments.of("ABC", 5, 20),
                Arguments.of("ABCDF", 10, 20),
                Arguments.of("ABCDFABCDFABCDF", 10, 14)
        );
    }

    @ParameterizedTest
    @MethodSource("provideInvalidDynamicRanges")
    void givenInvalidDynamicRange_whenCreate_thenThrowException(int minLength, int maxLength) {

        InvalidConfigurationException exception = assertThrows(InvalidConfigurationException.class, () -> new DefaultAliasBeneficiaryValidator(minLength, maxLength));
        assertEquals(DefaultErrorMessage.of("", "Max length must be grater then min length"), exception.getError());
    }

    private static Stream<Arguments> provideInvalidDynamicRanges() {
        return Stream.of(
                Arguments.of(5, 4),
                Arguments.of(10, 6)
        );
    }

    @ParameterizedTest
    @MethodSource("provideNonPositiveRangesValues")
    void givenNonPositiveRangeValues_whenCreate_thenThrowException(int minLength, int maxLength) {
        InvalidConfigurationException exception = assertThrows(InvalidConfigurationException.class, () -> new DefaultAliasBeneficiaryValidator(minLength, maxLength));
        assertEquals(DefaultErrorMessage.of("", "Max length and min length must be grater than zero"), exception.getError());
    }

    private static Stream<Arguments> provideNonPositiveRangesValues() {
        return Stream.of(
                Arguments.of(-5, 0),
                Arguments.of(0, 5),
                Arguments.of(-5, 1),
                Arguments.of(-10, -6)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"aaaaa", "ddd123", "wwww4"})
    void givenLowerCaseAlias_whenValidate_thenThrowException(String alias) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(5, 20);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        assertEquals(TransactionErrors.ALIAS_MUST_BE_UPPER_CASE, exception.getError());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1AAAA", "2BBBB", "1A12345"})
    void givenAliasStartingWithNumber_whenValidate_thenThrowException(String alias) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(5, 20);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        assertEquals(TransactionErrors.ALIAS_MUST_START_WITH_LETTER, exception.getError());
    }

    @ParameterizedTest
    @ValueSource(strings = {"AA*AA", "B@BBB", "A+12345"})
    void givenAliasNotAlphanumeric_whenValidate_thenThrowException(String alias) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(5, 20);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        assertEquals(TransactionErrors.ALIAS_MUST_BE_ALPHANUMERIC, exception.getError());
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABCD123", "AB589", "ABCD1235MA"})
    void givenValidAlias_whenValidate_thenDoseNotThrow(String value) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(5, 20);
        assertDoesNotThrow(() -> validator.validate(value));
    }
}