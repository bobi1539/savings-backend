package com.zero.savings.persistence.shared.specification;

import com.zero.savings.domain.shared.string.StringUtils;
import com.zero.savings.persistence.shared.string.QueryStringUtils;
import org.springframework.data.jpa.domain.Specification;

public final class SpecificationUtils {

    private SpecificationUtils() {

    }

    public static <T> Specification<T> stringLike(String attribute, String value) {
        return (root, query, cb) -> {
            if (StringUtils.isBlank(value)) {
                return null;
            }
            return cb.like(cb.lower(root.get(attribute)), QueryStringUtils.likeContains(value.toLowerCase()));
        };
    }
}
