package com.zero.savings.persistence.util;

import org.springframework.data.jpa.domain.Specification;

public final class SpecificationUtil {

    private SpecificationUtil() {

    }

    public static <T> Specification<T> stringLike(String attribute, String value) {
        return (root, query, cb) -> {
            if (StringUtil.isBlank(value)) {
                return null;
            }
            return cb.like(cb.lower(root.get(attribute)), StringUtil.queryLike(value.toLowerCase()));
        };
    }
}
