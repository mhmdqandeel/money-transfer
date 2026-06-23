package com.progressoft.aiva.induction.money.transfer.core.user.entity;

import com.progressoft.aiva.induction.money.transfer.core.shared.entity.BaseEntity;
import com.progressoft.aiva.induction.money.transfer.core.user.embeded.entity.UserType;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User extends BaseEntity implements UserIdentity {

    @Column(unique = true, nullable = false)
    private String username;
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private UserType type;

    public User(String uuid,
                Instant createdAt,
                String username,
                String password) {
        super(uuid, createdAt);
        this.username = username;
        this.password = password;
    }
}
