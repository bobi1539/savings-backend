package com.zero.savings.domain.classroom.exception;

import com.zero.savings.domain.exception.DomainExceptionCategory;
import com.zero.savings.domain.exception.DomainExceptionCode;
import lombok.Getter;

@Getter
public enum ClassroomExceptionCode implements DomainExceptionCode {

    CLASSROOM_NOT_FOUND(DomainExceptionCategory.NOT_FOUND, "Classroom not found"),
    CLASSROOM_ALREADY_EXIST(DomainExceptionCategory.VALIDATION, "Classroom already exist"),
    ;

    private final DomainExceptionCategory category;
    private final String message;

    ClassroomExceptionCode(DomainExceptionCategory category, String message) {
        this.category = category;
        this.message = message;
    }

    @Override
    public String getCode() {
        return this.name();
    }
}
