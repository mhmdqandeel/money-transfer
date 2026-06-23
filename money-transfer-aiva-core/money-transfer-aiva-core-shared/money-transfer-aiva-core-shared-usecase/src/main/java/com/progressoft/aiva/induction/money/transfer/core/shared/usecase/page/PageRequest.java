package com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PageRequest<T> {
    private final int page;
    private final int size;
    private final T request;
}
