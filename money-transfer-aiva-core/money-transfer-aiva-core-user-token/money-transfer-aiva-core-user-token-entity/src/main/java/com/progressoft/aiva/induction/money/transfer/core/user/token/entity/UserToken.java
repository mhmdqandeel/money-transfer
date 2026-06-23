package com.progressoft.aiva.induction.money.transfer.core.user.token.entity;

import com.progressoft.aiva.induction.money.transfer.core.shared.entity.BaseEntity;
import com.progressoft.aiva.induction.money.transfer.core.user.entity.User;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;


@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class UserToken extends BaseEntity implements UserTokenIdentity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_uuid")
    private User user;

    @Enumerated(EnumType.STRING)
    private TokenStatus status;

    private LocalDateTime lastUsedAt;

    public UserToken(String uuid,
                     User user,
                     Instant createdAt,
                     TokenStatus status,
                     LocalDateTime lastUsedAt) {
        super(uuid, createdAt);
        this.user = user;
        this.status = status;
        this.lastUsedAt = lastUsedAt;
    }
}
