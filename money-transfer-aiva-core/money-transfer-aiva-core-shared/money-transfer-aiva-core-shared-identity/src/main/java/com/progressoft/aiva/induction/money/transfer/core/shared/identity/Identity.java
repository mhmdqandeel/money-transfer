package com.progressoft.aiva.induction.money.transfer.core.shared.identity;

import java.time.Instant;

public interface Identity {
    String getUuid();

    Instant getCreatedAt();
}
