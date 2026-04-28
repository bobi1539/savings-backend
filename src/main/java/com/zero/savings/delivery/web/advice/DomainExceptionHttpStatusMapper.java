package com.zero.savings.delivery.web.advice;

import com.zero.savings.domain.exception.DomainExceptionCategory;
import org.springframework.http.HttpStatus;

import java.util.Map;

public final class DomainExceptionHttpStatusMapper {

    private static final Map<DomainExceptionCategory, HttpStatus> HTTP_STATUS_MAP = Map.of(
            DomainExceptionCategory.CONFLICT, HttpStatus.UNPROCESSABLE_CONTENT,
            DomainExceptionCategory.VALIDATION, HttpStatus.BAD_REQUEST,
            DomainExceptionCategory.NOT_FOUND, HttpStatus.NOT_FOUND
    );

    private DomainExceptionHttpStatusMapper() {

    }

    public static HttpStatus map(DomainExceptionCategory category) {
        return HTTP_STATUS_MAP.getOrDefault(category, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
