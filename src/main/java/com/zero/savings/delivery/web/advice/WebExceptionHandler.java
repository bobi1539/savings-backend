package com.zero.savings.delivery.web.advice;

import com.zero.savings.delivery.web.code.ErrorApiCode;
import com.zero.savings.delivery.web.dto.ApiResponse;
import com.zero.savings.domain.exception.DomainException;
import com.zero.savings.domain.exception.DomainExceptionCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackages = "com.zero.savings.delivery.web")
@RequiredArgsConstructor
@Slf4j
public class WebExceptionHandler {

    @ExceptionHandler(DomainException.class)
    public ApiResponse<Void> handle(DomainException e) {
        log.warn("Domain exception handled. code={}", e.getExceptionCode().getCode(), e);

        DomainExceptionCode exceptionCode = e.getExceptionCode();
        HttpStatus status = DomainExceptionHttpStatusMapper.map(exceptionCode.getCategory());
        ErrorApiCode apiCode = ErrorApiCode.of(status, exceptionCode);
        return ApiResponse.error(apiCode);
    }

    @ExceptionHandler(Exception.class)
    public ApiResponse<Void> handle(Exception e) {
        log.error("Unexpected error", e);

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        String message = "Internal server error";
        ErrorApiCode apiCode = ErrorApiCode.of(status, status.name(), message);
        return ApiResponse.error(apiCode);
    }
}
