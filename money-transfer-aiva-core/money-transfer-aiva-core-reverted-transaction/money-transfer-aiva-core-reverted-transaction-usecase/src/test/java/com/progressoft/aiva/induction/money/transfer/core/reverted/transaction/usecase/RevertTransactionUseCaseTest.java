package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.request.DepositRequest;
import com.progressoft.aiva.induction.money.transfer.core.account.identity.AccountIdentity;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionCreator;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.dao.RevertedTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.DomainRevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.identity.RevertedTransactionIdentity;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.domain.RevertTransactionUseCase;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.usecase.errors.RevertTransactionErrors;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.NotAcceptableException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RevertTransactionUseCaseTest {

    @Mock
    RevertedTransactionDao revertedTransactionDao;

    @Mock
    AccountUseCaseDomainFactory accountUseCaseDomainFactory;

    @Mock
    FunctionalUseCase<DepositRequest, AccountIdentity> depositAmountUseCase;

    @Mock
    RevertedTransactionCreator revertedTransactionCreator;

    @Mock
    RevertedTransactionIdentity createdRevertedTransaction;

    @Mock
    RevertedTransactionIdentity savedRevertedTransaction;

    @Mock
    TransactionIdentity transaction;

    @Mock
    AccountIdentity debitAccount;

    @InjectMocks
    RevertTransactionUseCase revertTransactionUseCase;

    @Captor
    ArgumentCaptor<DepositRequest> depositRequestCaptor;

    @Test
    void givenValidRequest_whenRevertTransaction_thenReturnRevertedTransactionUuid() {

        String transactionUuid = "transaction-uuid";
        String reason = "manual revert";
        String revertedTransactionUuid = "reverted-uuid";

        DomainRevertTransactionRequest request = new DomainRevertTransactionRequest(transaction, reason);

        when(transaction.getUuid()).thenReturn(transactionUuid);
        when(transaction.getDebitAccount()).thenReturn(debitAccount);
        when(transaction.getAmount()).thenReturn(BigDecimal.TEN);
        when(revertedTransactionDao.isExists(transactionUuid)).thenReturn(false);
        when(accountUseCaseDomainFactory.depositAmountUseCase()).thenReturn(depositAmountUseCase);
        when(revertedTransactionDao.creator()).thenReturn(revertedTransactionCreator);
        when(revertedTransactionCreator.transactionIdentity(transaction)).thenReturn(revertedTransactionCreator);
        when(revertedTransactionCreator.reason(reason)).thenReturn(revertedTransactionCreator);
        when(revertedTransactionCreator.create()).thenReturn(createdRevertedTransaction);
        when(revertedTransactionDao.save(createdRevertedTransaction)).thenReturn(savedRevertedTransaction);
        when(savedRevertedTransaction.getUuid()).thenReturn(revertedTransactionUuid);

        String actual = revertTransactionUseCase.execute(request);

        assertEquals(revertedTransactionUuid, actual);
        verify(revertedTransactionDao).isExists(transactionUuid);
        verify(accountUseCaseDomainFactory).depositAmountUseCase();
        verify(depositAmountUseCase).execute(depositRequestCaptor.capture());
        assertSame(debitAccount, depositRequestCaptor.getValue().account());
        assertEquals(BigDecimal.TEN, depositRequestCaptor.getValue().amount());
        verify(revertedTransactionDao).creator();
        verify(revertedTransactionCreator).transactionIdentity(transaction);
        verify(revertedTransactionCreator).reason(reason);
        verify(revertedTransactionCreator).create();
        verify(revertedTransactionDao).save(createdRevertedTransaction);

    }

    @Test
    void givenExistingRevertedTransaction_whenRevertTransaction_thenThrowException() {

        String transactionUuid = "transaction-uuid";
        DomainRevertTransactionRequest request = new DomainRevertTransactionRequest(transaction, "manual revert");

        when(transaction.getUuid()).thenReturn(transactionUuid);
        when(revertedTransactionDao.isExists(transactionUuid)).thenReturn(true);

        NotAcceptableException exception = assertThrows(NotAcceptableException.class, () -> revertTransactionUseCase.execute(request));

        assertEquals(RevertTransactionErrors.REVERT_TRANSACTION_ALREADY_EXIST, exception.getError());
        verify(revertedTransactionDao).isExists(transactionUuid);
        verifyNoInteractions(accountUseCaseDomainFactory);
        verify(revertedTransactionDao, never()).creator();
        verify(revertedTransactionDao, never()).save(createdRevertedTransaction);

    }

}