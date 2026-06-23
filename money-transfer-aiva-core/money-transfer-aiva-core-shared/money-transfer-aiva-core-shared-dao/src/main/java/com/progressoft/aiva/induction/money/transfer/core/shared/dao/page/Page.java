package com.progressoft.aiva.induction.money.transfer.core.shared.dao.page;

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
