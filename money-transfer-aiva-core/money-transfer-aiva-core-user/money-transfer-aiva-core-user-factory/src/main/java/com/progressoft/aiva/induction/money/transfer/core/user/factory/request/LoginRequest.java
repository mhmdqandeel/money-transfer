package com.progressoft.aiva.induction.money.transfer.core.user.factory.request;

import jakarta.validation.constraints.NotNull;

public record LoginRequest(@NotNull(message = "username must be not null") String username,
                           @NotNull(message = "password must be not null") String password) {
}
