package com.progressoft.aiva.induction.money.transfer.core.shared.dao.page;

import java.util.List;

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
