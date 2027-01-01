package com.paoding.controller;

import com.paoding.controller.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import java.nio.charset.StandardCharsets;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.MissingServletRequestParameterException;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler({IllegalArgumentException.class, MissingServletRequestParameterException.class,
            MethodArgumentTypeMismatchException.class})
    public org.springframework.http.ResponseEntity<ErrorResponse> handleBadRequest(Exception exception) {
        String message = exception instanceof MissingServletRequestParameterException
                ? "缺少请求参数: " + ((MissingServletRequestParameterException) exception).getParameterName()
                : exception.getMessage();
        return org.springframework.http.ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .contentType(new MediaType(MediaType.APPLICATION_JSON, StandardCharsets.UTF_8))
                .body(new ErrorResponse(message));
    }
}
