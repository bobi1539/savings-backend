package com.zero.savings.delivery.web.advice;

import com.zero.savings.delivery.web.dto.ApiResponse;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice(basePackages = "com.zero.savings.delivery.web")
public class ApiResponseHttpStatusAdvice implements ResponseBodyAdvice<ApiResponse<?>> {

    @Override
    public boolean supports(
            MethodParameter returnType,
            @NonNull Class<? extends HttpMessageConverter<?>> converterType
    ) {
        return ApiResponse.class.isAssignableFrom(returnType.getParameterType());
    }

    @Override
    public @Nullable ApiResponse<?> beforeBodyWrite(
            @Nullable ApiResponse<?> body,
            @NonNull MethodParameter returnType,
            @NonNull MediaType selectedContentType,
            @NonNull Class<? extends HttpMessageConverter<?>> selectedConverterType,
            @NonNull ServerHttpRequest request,
            @NonNull ServerHttpResponse response
    ) {
        if (body != null && body.getHttpStatus() != null) {
            response.setStatusCode(body.getHttpStatus());
        }
        return body;
    }
}
