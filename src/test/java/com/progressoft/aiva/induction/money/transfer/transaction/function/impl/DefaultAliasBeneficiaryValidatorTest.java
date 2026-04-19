package com.progressoft.aiva.induction.money.transfer.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.transaction.function.BeneficiaryValidator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class DefaultAliasBeneficiaryValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"AAA", "D123", "W4WW"})
    void givenInvalidLengthAlias_whenValidate_thenThrowException(String alias) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(5, 20);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        assertEquals("Alias length should be between 5 and 20", exception.getMessage());
    }

    @ParameterizedTest
    @MethodSource("provideAliasWithDynamicRange")
    void givenInvalidLengthAliasWithDynamicRange_whenValidate_thenThrowExceptionWithDynamicMessage(String alias, int minLength, int maxLength) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(minLength, maxLength);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        assertEquals(String.format("Alias length should be between %s and %s", minLength, maxLength), exception.getMessage());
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

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> new DefaultAliasBeneficiaryValidator(minLength, maxLength));
        assertEquals("Max length must be grater then min length", exception.getMessage());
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
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> new DefaultAliasBeneficiaryValidator(minLength, maxLength));
        assertEquals("Max length and min length must be grater than zero", exception.getMessage());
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
        assertEquals("Alias must be in upper case", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1AAAA", "2BBBB", "1A12345"})
    void givenAliasStartingWithNumber_whenValidate_thenThrowException(String alias) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(5, 20);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        assertEquals("Alias must start with letter", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"AA*AA", "B@BBB", "A+12345"})
    void givenAliasNotAlphanumeric_whenValidate_thenThrowException(String alias) {
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(5, 20);
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(alias));
        assertEquals("Alias must only contain letters and numbers", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABCD123", "AB589", "ABCD1235MA"})
    void givenValidAlias_whenValidate_thenDoseNotThrow(String value){
        BeneficiaryValidator validator = new DefaultAliasBeneficiaryValidator(5, 20);
        assertDoesNotThrow(() -> validator.validate(value));
    }
}