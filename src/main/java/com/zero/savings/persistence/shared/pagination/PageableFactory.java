package com.zero.savings.persistence.shared.pagination;

import com.zero.savings.domain.shared.pagination.PageQuery;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public final class PageableFactory {

    private PageableFactory() {

    }

    public static Pageable from(PageQuery query) {
        return PageRequest.of(query.getPage(), query.getSize());
    }
}
