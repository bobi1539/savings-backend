package com.zero.savings.application.util;

public final class PageUtil {

    private PageUtil() {

    }

    public static int resolvePageNumber(int pageFromClient) {
        if (pageFromClient < 1) {
            throw new IllegalArgumentException("Page number must be greater than or equal to 1");
        }
        return pageFromClient - 1;
    }

    public static int calculateTotalPages(long totalElements, int size) {
        return (int) Math.ceil((double) totalElements / size);
    }
}
