package com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page;

import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:37, Sunday, 4/26/26**
 */
public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
}
