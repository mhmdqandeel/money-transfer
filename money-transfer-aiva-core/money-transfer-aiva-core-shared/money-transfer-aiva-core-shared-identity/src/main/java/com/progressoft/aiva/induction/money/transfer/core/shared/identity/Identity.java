package com.progressoft.aiva.induction.money.transfer.core.shared.identity;

import java.time.Instant;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:07, Monday, 4/27/26**
 */
public interface Identity {
    String getUuid();

    Instant getCreatedAt();
}
