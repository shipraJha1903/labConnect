package com.labconnect.aggregator.advice;

import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(
            MethodParameter returnType,
            Class<? extends HttpMessageConverter<?>> converterType) {

        return !ApiResponse.class.isAssignableFrom(
                returnType.getParameterType())
                && !ApiError.class.isAssignableFrom(
                returnType.getParameterType());
    }

    @Override
    public Object beforeBodyWrite(
            Object body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class<? extends HttpMessageConverter<?>> selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response) {

        if (body == null) {
            return ApiResponse.builder()
                    .success(true)
                    .message("Operation successful")
                    .data(null)
                    .timestamp(LocalDateTime.now())
                    .build();
        }

        return ApiResponse.builder()
                .success(true)
                .message("Request successful")
                .data(body)
                .timestamp(LocalDateTime.now())
                .build();
    }
}