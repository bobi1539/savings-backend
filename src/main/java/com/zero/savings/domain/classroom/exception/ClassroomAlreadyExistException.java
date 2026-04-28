package com.zero.savings.domain.classroom.exception;

import com.zero.savings.domain.exception.DomainException;
import com.zero.savings.domain.exception.DomainExceptionCode;

public class ClassroomAlreadyExistException extends DomainException {

    @Override
    public DomainExceptionCode getExceptionCode() {
        return ClassroomExceptionCode.CLASSROOM_ALREADY_EXIST;
    }
}
