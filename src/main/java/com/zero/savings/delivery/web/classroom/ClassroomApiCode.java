package com.zero.savings.delivery.web.classroom;

import com.zero.savings.delivery.web.code.ApiCode;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ClassroomApiCode implements ApiCode {

    GET_SUCCESS(HttpStatus.OK, "Get classroom success"),
    CREATE_SUCCESS(HttpStatus.CREATED, "Create classroom success"),
    UPDATE_SUCCESS(HttpStatus.ACCEPTED, "Update classroom success"),
    ;

    private final HttpStatus httpStatus;
    private final String message;

    ClassroomApiCode(HttpStatus httpStatus, String message) {
        this.httpStatus = httpStatus;
        this.message = message;
    }

    @Override
    public String getCode() {
        return "CLASSROOM_" + this.name();
    }
}
