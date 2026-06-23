package com.progressoft.aiva.induction.money.transfer.core.user.token.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.entity.UserToken;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserTokenRepository extends JpaRepository<UserToken, String> {

    @Modifying
    @Query(value = """
            UPDATE user_token
            SET status = 'DENIED'
            WHERE user_uuid = :userId
              AND status = 'ACTIVE'
              AND uuid NOT IN (
                    SELECT uuid
                    FROM (
                        SELECT uuid
                        FROM user_token
                        WHERE user_uuid = :userId
                          AND status = 'ACTIVE'
                        ORDER BY created_at DESC
                        LIMIT :keepLast
                    ) t
              )
            """, nativeQuery = true)
    int updateActiveTokenWithLimit(
            @Param("userId") String userId,
            @Param("keepLast") int keepLast);

    @Modifying
    @Query("""
                UPDATE UserToken ut
                SET ut.status = :status
                WHERE ut.user.uuid = :userId
                  AND ut.status = TokenStatus.ACTIVE
            """)
    int updateAllTokensStatusByUserUuid(@Param("userId") String userId, @Param("status") TokenStatus status);

    Optional<UserTokenIdentity> findByUuidAndStatus(String uuid, TokenStatus status);
}