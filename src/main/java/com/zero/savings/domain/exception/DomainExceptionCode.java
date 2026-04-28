package com.zero.savings.domain.exception;

public interface DomainExceptionCode {

    DomainExceptionCategory getCategory();

    String getCode();

    String getMessage();
}
