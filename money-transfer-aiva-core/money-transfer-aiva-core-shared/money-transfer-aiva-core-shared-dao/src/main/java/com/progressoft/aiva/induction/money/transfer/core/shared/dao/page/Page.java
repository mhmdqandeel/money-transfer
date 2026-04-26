package com.progressoft.aiva.induction.money.transfer.core.shared.dao.page;

/**
 * @author By **Saif Al-Naimat**
 * @at **17:06, Sunday, 4/26/26**
 */
public record Page(
        int page,
        int size,
        Direction direction
) {

    public static Page of(int page, int size, Direction direction) {
        return new Page(page, size, direction);
    }

    public static Page of(int page, int size) {
        return new Page(page, size, Direction.ASC);
    }

    public static Page of(int size) {
        return new Page(0, size, Direction.ASC);
    }
}
