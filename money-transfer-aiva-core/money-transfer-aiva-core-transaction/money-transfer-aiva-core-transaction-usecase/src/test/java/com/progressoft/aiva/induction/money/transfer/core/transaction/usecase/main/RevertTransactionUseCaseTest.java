//package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main;
//
//import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.RevertedTransactionUseCaseDomainFactory;
//import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.DomainRevertTransactionRequest;
//import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
//import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
//import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
//import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
//import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.RevertTransactionRequest;
//import com.progressoft.aiva.induction.money.transfer.core.transaction.identity.TransactionIdentity;
//import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.errors.TransactionErrors;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.ArgumentCaptor;
//import org.mockito.Captor;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertSame;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.never;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.verifyNoInteractions;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//class RevertTransactionUseCaseTest {
//
//    @Mock
//    RevertedTransactionUseCaseDomainFactory revertedTransactionUseCaseDomainFactory;
//
//    @Mock
//    TransactionDao transactionDao;
//
//    @Mock
//    FunctionalUseCase<DomainRevertTransactionRequest, String> domainRevertTransactionUseCase;
//
//    @Mock
//    TransactionExecuter transactionExecuter;
//
//    @Mock
//    TransactionIdentity transactionIdentity;
//
//    @InjectMocks
//    RevertTransactionUseCase revertTransactionUseCase;
//
//    @Captor
//    ArgumentCaptor<DomainRevertTransactionRequest> domainRequestCaptor;
//
//    @Test
//    void givenExistingTransaction_whenExecute_thenReturnRevertedTransactionUuid() {
//
//        String transactionUuid = "transaction-uuid";
//        String reason = "manual revert";
//        String revertedTransactionUuid = "reverted-uuid";
//
//        RevertTransactionRequest request = new RevertTransactionRequest(transactionUuid, reason);
//
//        when(transactionDao.find(transactionUuid)).thenReturn(Optional.of(transactionIdentity));
//        when(revertedTransactionUseCaseDomainFactory.domainRevertTransactionUseCase()).thenReturn(domainRevertTransactionUseCase);
//        when(domainRevertTransactionUseCase.execute(any())).thenReturn(revertedTransactionUuid);
//
//        String actual = revertTransactionUseCase.execute(request);
//
//        assertEquals(revertedTransactionUuid, actual);
//        verify(transactionDao).find(transactionUuid);
//        verify(revertedTransactionUseCaseDomainFactory).domainRevertTransactionUseCase();
//        verify(domainRevertTransactionUseCase).execute(domainRequestCaptor.capture());
//        assertSame(transactionIdentity, domainRequestCaptor.getValue().transaction());
//        assertEquals(reason, domainRequestCaptor.getValue().reason());
//
//    }
//
//    @Test
//    void givenMissingTransaction_whenExecute_thenThrowException() {
//
//        String transactionUuid = "transaction-uuid";
//        RevertTransactionRequest request = new RevertTransactionRequest(transactionUuid, "revert");
//
//        when(transactionDao.find(transactionUuid)).thenReturn(Optional.empty());
//        when(transactionExecuter.execute(org.mockito.ArgumentMatchers.any())).thenAnswer(invocation -> invocation.getArgument(0, java.util.function.Supplier.class).get());
//
//        BadRequestException exception = assertThrows(BadRequestException.class, () -> revertTransactionUseCase.execute(request));
//
//        assertEquals(TransactionErrors.TRANSACTION_NOT_FOUND, exception.getError());
//        verify(transactionDao).find(transactionUuid);
//        verify(transactionExecuter).execute(org.mockito.ArgumentMatchers.any());
//        verifyNoInteractions(revertedTransactionUseCaseDomainFactory);
//        verify(domainRevertTransactionUseCase, never()).execute(domainRequestCaptor.capture());
//
//    }
//}