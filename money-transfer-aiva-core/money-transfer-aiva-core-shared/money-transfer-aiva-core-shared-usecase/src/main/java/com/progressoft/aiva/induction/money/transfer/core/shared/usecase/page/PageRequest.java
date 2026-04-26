package com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:52, Sunday, 4/26/26**
 */
@Getter
@AllArgsConstructor
public class PageRequest<T> {
    private final T request;
    private final int page;
    private final int size;
}
