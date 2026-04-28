package com.zero.savings.delivery.web.code;

import com.zero.savings.domain.exception.DomainExceptionCode;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ErrorApiCode implements ApiCode {

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    private ErrorApiCode(HttpStatus status, String code, String message) {
        this.httpStatus = status;
        this.code = code;
        this.message = message;
    }

    public static ErrorApiCode of(HttpStatus status, DomainExceptionCode domainExceptionCode) {
        return new ErrorApiCode(status, domainExceptionCode.getCode(), domainExceptionCode.getMessage());
    }

    public static ErrorApiCode of(HttpStatus status, String code, String message) {
        return new ErrorApiCode(status, code, message);
    }
}
