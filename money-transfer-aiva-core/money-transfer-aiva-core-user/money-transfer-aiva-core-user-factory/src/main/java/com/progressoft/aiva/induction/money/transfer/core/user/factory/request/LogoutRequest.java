package com.progressoft.aiva.induction.money.transfer.core.user.factory.request;

import jakarta.validation.constraints.NotNull;

public record LogoutRequest(@NotNull(message = "user uuid must be not null") String uuid) {
}
