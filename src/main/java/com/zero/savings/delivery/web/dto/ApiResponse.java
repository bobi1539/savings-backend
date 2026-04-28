package com.zero.savings.delivery.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.zero.savings.delivery.web.code.ApiCode;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({
        "success",
        "code",
        "message",
        "data"
})
public class ApiResponse<T> {

    @JsonIgnore
    private final HttpStatus httpStatus;

    private final boolean success;
    private final String code;
    private final String message;
    private final T data;

    private ApiResponse(
            HttpStatus httpStatus,
            boolean success,
            String code,
            String message,
            T data
    ) {
        this.httpStatus = httpStatus;
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(ApiCode apiCode, T data) {
        return new ApiResponse<>(
                apiCode.getHttpStatus(),
                true,
                apiCode.getCode(),
                apiCode.getMessage(),
                data
        );
    }

    public static ApiResponse<Void> error(ApiCode apiCode) {
        return new ApiResponse<>(
                apiCode.getHttpStatus(),
                false,
                apiCode.getCode(),
                apiCode.getMessage(),
                null
        );
    }
}
