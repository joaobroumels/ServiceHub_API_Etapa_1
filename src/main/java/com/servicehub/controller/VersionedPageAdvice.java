package com.servicehub.controller;

import com.servicehub.dto.PageResponse;
import java.util.Map;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.*;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice
public class VersionedPageAdvice implements ResponseBodyAdvice<Object> {
    public boolean supports(MethodParameter method, Class<? extends HttpMessageConverter<?>> converter) {
        return method.getParameterType() == PageResponse.class;
    }

    public Object beforeBodyWrite(Object body, MethodParameter method, MediaType media,
            Class<? extends HttpMessageConverter<?>> converter, ServerHttpRequest request, ServerHttpResponse response) {
        if (!(body instanceof PageResponse<?> page) || !request.getURI().getPath().startsWith("/api/v1/")) return body;
        return Map.of("content", page.content(), "page", Map.of(
                "number", page.page(), "size", page.size(), "totalElements", page.totalElements(),
                "totalPages", page.totalPages()));
    }
}
