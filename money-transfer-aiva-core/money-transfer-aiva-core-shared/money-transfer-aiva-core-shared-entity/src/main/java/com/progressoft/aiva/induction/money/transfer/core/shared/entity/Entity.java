package com.progressoft.aiva.induction.money.transfer.core.shared.entity;

import lombok.Data;

import java.time.Instant;
import java.util.UUID;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:44, Monday, 4/27/26**
 */
@Data
public abstract class Entity {
    private final String uuid;
    private final Instant createdAt;
}
