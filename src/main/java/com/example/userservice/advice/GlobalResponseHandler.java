package com.example.userservice.advice;

import com.example.userservice.payload.ApiResponse;
import org.springframework.core.MethodParameter;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.*;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType,
                            Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {

        String path = request.getURI().getPath();

        // 🔥 Skip auth endpoints
        if (path.startsWith("/auth")) {
            return body;
        }

        // Avoid double wrapping
        if (body instanceof ApiResponse) {
            return body;
        }

        int status = 200;

        if (response instanceof ServletServerHttpResponse servletResponse) {
            status = servletResponse.getServletResponse().getStatus();
        }

        ApiResponse<Object> apiResponse = new ApiResponse<>(
                LocalDateTime.now(),
                status,
                "Success",
                body
        );

        // 🔥 Fix for String responses
        if (body instanceof String) {
            return new ResponseEntity<>(apiResponse, HttpStatus.valueOf(status));
        }

        return apiResponse;
    }
}