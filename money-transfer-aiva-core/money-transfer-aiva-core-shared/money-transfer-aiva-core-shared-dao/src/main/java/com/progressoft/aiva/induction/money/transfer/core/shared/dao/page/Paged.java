package com.progressoft.aiva.induction.money.transfer.core.shared.dao.page;

import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:41, Sunday, 4/26/26**
 */

public record Paged<T>(
        List<T> content,
        PageData pageData
) {
    public record PageData(
            int page,
            int size,
            long totalElements,
            int totalPages
    ) {
    }
}
