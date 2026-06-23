package com.progressoft.aiva.induction.money.transfer.core.user.usecase.mian;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.ConsumerUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LogoutRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.UserTokenUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.request.DenyAllTokensRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LogoutUseCaseTest {

    @Mock
    private UserTokenUseCaseDomainFactory useCaseDomainFactory;

    @Mock
    private TransactionExecuter transactionExecuter;

    @Mock
    private ConsumerUseCase<DenyAllTokensRequest> denyAllTokensUseCase;

    @InjectMocks
    private LogoutUseCase logoutUseCase;

    @Test
    void givenValidRequest_whenExecute_thenDenyAllTokensAndCommitTransaction() {
        // Given
        String uuid = "user-123";
        LogoutRequest request = new LogoutRequest(uuid);

        when(useCaseDomainFactory.denyAllTokensUseCase()).thenReturn(denyAllTokensUseCase);
        // Make transactionExecuter actually run the passed Runnable so inner use case is invoked
        doAnswer(invocation -> {
            Runnable runnable = invocation.getArgument(0);
            runnable.run();
            return null;
        }).when(transactionExecuter).executeWithoutResult(any());

        // When
        logoutUseCase.execute(request);

        // Then
        verify(transactionExecuter).executeWithoutResult(any());
        verify(useCaseDomainFactory).denyAllTokensUseCase();
        verify(denyAllTokensUseCase).execute(argThat(r -> r.userUuid().equals(uuid)));
        verifyNoMoreInteractions(transactionExecuter, useCaseDomainFactory, denyAllTokensUseCase);
    }
}