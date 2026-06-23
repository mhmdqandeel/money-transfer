package com.progressoft.aiva.induction.money.transfer.core.user.token.function;

import com.progressoft.aiva.induction.money.transfer.core.user.token.function.dto.TokenPayload;

public interface TokenGenerator {
    String generate(TokenPayload tokenPayload);
}