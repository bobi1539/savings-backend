package com.zero.savings.domain.exception;

public abstract class DomainException extends RuntimeException {

    protected DomainException() {
        super();
    }

    public abstract DomainExceptionCode getExceptionCode();
}
