package com.zero.savings.persistence.shared.pagination;

import com.zero.savings.domain.shared.pagination.PageResult;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

public final class PageMapper {

    private PageMapper() {

    }

    public static <E, D> PageResult<D> toPageResult(Page<E> page, Function<E, D> mapper) {
        List<D> items = page
                .getContent()
                .stream()
                .map(mapper)
                .toList();

        return new PageResult<>(items, page.getTotalElements());
    }
}
