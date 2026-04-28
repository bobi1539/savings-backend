package com.zero.savings.domain.shared.pagination;

import lombok.Getter;

@Getter
public class PageQuery {

    private final int page;
    private final int size;

    private PageQuery(int page, int size) {
        this.page = page;
        this.size = size;
    }

    public static PageQuery build(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("page must be >= 0");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("size must be > 0");
        }
        return new PageQuery(page, size);
    }
}
