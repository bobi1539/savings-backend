package com.zero.savings.application.shared.pagination;

public final class PaginationCalculator {

    private PaginationCalculator() {

    }

    public static int calculateTotalPages(long totalElements, int size) {
        return (int) Math.ceil((double) totalElements / size);
    }
}
