package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.main;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DeductAmountRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.fakes.FakeAccountIdentityImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.NotAcceptableException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ServerInternalError;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes.FakeAccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes.FakeInvalidBeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes.FakeInvalidAmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes.FakeTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes.FakeValidAmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes.FakeValidBeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main.MakeTransactionUseCase;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
class MakeTransactionUseCaseTest {

    private int validFindAccountByAccountNumberUseCaseCounter;
    private int validDeductFromAccountUseCaseCounter;

    private TransactionExecuter getSimpleTransactionExecuter() {
        return new TransactionExecuter() {
            @Override
            public <T> T execute(java.util.function.Supplier<T> supplier) {
                return supplier.get();
            }

            @Override
            public void executeWithoutResult(Runnable runnable) {
                runnable.run();
            }
        };
    }

    @Test
    void givenInvalidAmount_whenExecute_thenThrowException() {
        FakeTransactionDao transactionDao = new FakeTransactionDao(new ArrayList<>());
        MakeTransactionUseCase useCase = new MakeTransactionUseCase(
                new FakeInvalidAmountValidator(),
                List.of(new FakeValidBeneficiaryValidator()),
                new FakeAccountUseCaseDomainFactory(null,null, null),
                transactionDao,
                getSimpleTransactionExecuter()
        );

        MakeTransactionRequest invalidRequest = new MakeTransactionRequest(
                "ACN", "Rashed", BeneficiaryType.ALIAS.name(), BigDecimal.TEN
        );

        var badRequestException = assertThrows(BadRequestException.class, () -> useCase.execute(invalidRequest));
        assertEquals("INVALID_AMNT", badRequestException.getError().getCode());
        assertEquals(0, transactionDao.getSaveCounter());
    }

    @Test
//    void givenInvalidMissingBeneficiaryType_whenExecute_thenThrow() {
    void givenFakeInvalidBeneficiaryValidator_whenExecute_thenThrow() {
        FakeTransactionDao transactionDao = new FakeTransactionDao(new ArrayList<>());
        MakeTransactionUseCase useCase = new MakeTransactionUseCase(
                new FakeValidAmountValidator(),
                List.of(new FakeInvalidBeneficiaryValidator()),
                new FakeAccountUseCaseDomainFactory(null, null, null),
                transactionDao,
                getSimpleTransactionExecuter()
        );

        MakeTransactionRequest invalidRequest = new MakeTransactionRequest(
                "ACN", "Rashed", BeneficiaryType.ALIAS.name(), BigDecimal.TEN
        );

        var badRequestException = assertThrows(BadRequestException.class, () -> useCase.execute(invalidRequest));
        assertEquals("INVALID_BENEFICIARY", badRequestException.getError().getCode());
        assertEquals(0, transactionDao.getSaveCounter());
    }

    @Test
    void givenMissingBeneficiaryValidator_whenExecute_thenThrow() {
        FakeTransactionDao transactionDao = new FakeTransactionDao(new ArrayList<>());
        MakeTransactionUseCase useCase = new MakeTransactionUseCase(
                new FakeValidAmountValidator(),
                List.of(new BeneficiaryValidator() {
                    @Override
                    public BeneficiaryType type() {
                        return BeneficiaryType.ALIAS;
                    }

                    @Override
                    public void validate(String input) {
                    }
                }),
                new FakeAccountUseCaseDomainFactory(null, null, null),
                transactionDao,
                getSimpleTransactionExecuter()
        );

        MakeTransactionRequest invalidRequest = new MakeTransactionRequest("ACN",
                "Rashed",
                BeneficiaryType.IBAN.name(), // No impl for IBAN
                BigDecimal.TEN);

        var serverInternalError = assertThrows(ServerInternalError.class, () -> useCase.execute(invalidRequest));
        assertEquals("Undefined Beneficiary Type: %s".formatted(BeneficiaryType.IBAN), serverInternalError.getError().getMessage());
        assertEquals(0, transactionDao.getSaveCounter());
    }

    @Test
    void givenNonExistingAccount_whenExecute_thenThrow() {
        FakeTransactionDao transactionDao = new FakeTransactionDao(new ArrayList<>());
        MakeTransactionUseCase useCase = new MakeTransactionUseCase(
                new FakeValidAmountValidator(),
                List.of(new FakeValidBeneficiaryValidator()),
                new FakeAccountUseCaseDomainFactory(
                        invalidFindAccountByAccountNumberUseCase(), null, null),
                transactionDao,
                getSimpleTransactionExecuter()
        );
        MakeTransactionRequest invalidAccountNoRequest = new MakeTransactionRequest(
                "I_DON'T_EXIST", "Rashed", BeneficiaryType.ALIAS.name(), BigDecimal.TEN
        );

        var notAcceptableException = assertThrows(NotAcceptableException.class, () -> useCase.execute(invalidAccountNoRequest));
        assertEquals("ACCNT_NOT_FOUND", notAcceptableException.getError().getCode());
        assertEquals(0, transactionDao.getSaveCounter());
    }

    @Test
    void givenInvalidDeductionUseCase_whenExecute_thenThrow() {
        FakeTransactionDao transactionDao = new FakeTransactionDao(new ArrayList<>());
        MakeTransactionUseCase useCase = new MakeTransactionUseCase(
                new FakeValidAmountValidator(),
                List.of(new FakeValidBeneficiaryValidator()),
                new FakeAccountUseCaseDomainFactory(
                        validFindAccountByAccountNumberUseCase(),
                        invalidDeductFromAccountUseCase(),
                        null),
                transactionDao,
                getSimpleTransactionExecuter()
        );

        MakeTransactionRequest invalidAccountNoRequest = new MakeTransactionRequest(
                "Rashed-100", "Rashed", BeneficiaryType.ALIAS.name(), BigDecimal.TEN
        );

        var notAcceptableException = assertThrows(NotAcceptableException.class, () -> useCase.execute(invalidAccountNoRequest));
        assertEquals("INVALID_DEDUCT", notAcceptableException.getError().getCode());
        assertEquals(0, transactionDao.getSaveCounter());
    }

    @Test
    void givenValidRequest_whenExecute_thenReturnTransactionUuid() {
        FakeTransactionDao transactionDao = new FakeTransactionDao(new ArrayList<>());
        FakeValidAmountValidator amountValidator = new FakeValidAmountValidator();
        FakeValidBeneficiaryValidator fakeValidBeneficiaryValidator = new FakeValidBeneficiaryValidator();

        MakeTransactionUseCase useCase = new MakeTransactionUseCase(
                amountValidator,
                List.of(fakeValidBeneficiaryValidator),
                new FakeAccountUseCaseDomainFactory(
                        validFindAccountByAccountNumberUseCase(),
                        validDeductFromAccountUseCase(),
                        null),
                transactionDao,
                getSimpleTransactionExecuter()
        );

        MakeTransactionRequest validRequest = new MakeTransactionRequest(
                "Rashed-100", "Rashed", BeneficiaryType.ALIAS.name(), BigDecimal.TEN
        );

        String transactionUuid = assertDoesNotThrow(() -> useCase.execute(validRequest));

        assertFalse(transactionUuid.isBlank());
        assertDoesNotThrow(() -> UUID.fromString(transactionUuid));
        assertEquals(1, transactionDao.getSaveCounter());
        assertEquals(1, amountValidator.getValidateCounter());
        assertEquals(validRequest.amount(), amountValidator.getCapturedAmount());
        assertEquals(validRequest.beneficiaryValue(), fakeValidBeneficiaryValidator.getCapturedInput());
        assertEquals(1, fakeValidBeneficiaryValidator.getValidateCounter());
        assertEquals(1, validFindAccountByAccountNumberUseCaseCounter);
        assertEquals(1, validDeductFromAccountUseCaseCounter);
    }

    private FunctionalUseCase<DeductAmountRequest, AccountIdentity> invalidDeductFromAccountUseCase() {
        return (request) -> {
            throw new NotAcceptableException(DefaultErrorMessage.of("INVALID_DEDUCT", ""));
        };
    }

    private FunctionalUseCase<DeductAmountRequest, AccountIdentity> validDeductFromAccountUseCase() {
        return (accountNumber) -> {
            validDeductFromAccountUseCaseCounter++;
            return new FakeAccountIdentityImpl(
                    UUID.randomUUID().toString(),
                    "Rashed-100",
                    BigDecimal.TEN,
                    "JOD",
                    Instant.now()
            );
        };
    }


    private FunctionalUseCase<String, AccountIdentity> invalidFindAccountByAccountNumberUseCase() {
        return (accountNumber) -> {
            throw new NotAcceptableException(DefaultErrorMessage.of("ACCNT_NOT_FOUND", ""));
        };
    }

    private FunctionalUseCase<String, AccountIdentity> validFindAccountByAccountNumberUseCase() {
        return (accountNumber) -> {
            validFindAccountByAccountNumberUseCaseCounter++;
            return new FakeAccountIdentityImpl(
                    UUID.randomUUID().toString(),
                    "Rashed-100",
                    BigDecimal.TEN,
                    "JOD",
                    Instant.now()
            );
        };
    }


}