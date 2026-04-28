package com.zero.savings.application.shared.pagination;

import com.zero.savings.domain.shared.pagination.PageQuery;

public final class PageMapper {

    private static final int DEFAULT_PAGE = 0;
    private static final int DEFAULT_SIZE = 10;

    private PageMapper() {

    }

    public static PageQuery toDomain(PageRequest request) {
        int page = resolvePage(request.getPage());
        int size = resolveSize(request.getSize());

        return PageQuery.build(page, size);
    }

    private static int resolvePage(Integer pageFromClient) {
        int page = pageFromClient != null ? pageFromClient : DEFAULT_PAGE;

        if (page < 1) {
            throw new IllegalArgumentException("page must be >= 1");
        }

        return page - 1; // convert to 0-based
    }

    private static int resolveSize(Integer sizeFromClient) {
        int size = sizeFromClient != null ? sizeFromClient : DEFAULT_SIZE;

        if (size <= 0) {
            throw new IllegalArgumentException("size must be > 0");
        }

        return size;
    }
}
