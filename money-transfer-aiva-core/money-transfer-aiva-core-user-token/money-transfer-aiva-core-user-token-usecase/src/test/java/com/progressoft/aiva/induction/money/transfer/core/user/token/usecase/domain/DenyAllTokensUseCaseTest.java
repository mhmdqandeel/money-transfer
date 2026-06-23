package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.request.DenyAllTokensRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DenyAllTokensUseCaseTest {

    @Mock
    private UserTokenDao userTokenDao;

    @InjectMocks
    private DenyAllTokensUseCase denyAllTokensUseCase;

    @Test
    void givenValidUserUuid_whenExecute_thenCallsDaoWithDeniedStatus() {
        // Given
        DenyAllTokensRequest request = new DenyAllTokensRequest("user-123");
        when(userTokenDao.updateAllTokensStatusByUserUuid("user-123", TokenStatus.DENIED)).thenReturn(2);

        // When
        denyAllTokensUseCase.execute(request);

        // Then
        verify(userTokenDao, times(1)).updateAllTokensStatusByUserUuid("user-123", TokenStatus.DENIED);
        verifyNoMoreInteractions(userTokenDao);
    }

}