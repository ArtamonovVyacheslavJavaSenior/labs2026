package com.example.helloworld.exception;

import com.example.helloworld.model.Request;
import com.example.helloworld.model.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@RestControllerAdvice
public class ExceptionHandlerAdvice {

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Response> handleValidation(MethodArgumentNotValidException e) {
        Request request = (e.getBindingResult().getTarget() instanceof Request r) ? r : null;

        String details = e.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .findFirst()
                .orElse("данные не прошли валидацию");

        Response response = Response.builder()
                .uid(request != null ? request.getUid() : "")
                .operationUid(request != null ? request.getOperationUid() : "")
                .systemTime(LocalDateTime.now(ZoneOffset.UTC).format(TIME_FORMAT))
                .code("failed")
                .errorCode("ValidationException")
                .errorMessage("Ошибка валидации (" + details + ")")
                .build();
        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Response> handleUnreadable(HttpMessageNotReadableException e) {
        return ResponseEntity.ok(unknown());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handleUnknown(Exception e) {
        return ResponseEntity.ok(unknown());
    }

    private Response unknown() {
        return Response.builder()
                .uid("")
                .operationUid("")
                .systemTime(LocalDateTime.now(ZoneOffset.UTC).format(TIME_FORMAT))
                .code("failed")
                .errorCode("UnknownException")
                .errorMessage("Произошла непредвиденная ошибка")
                .build();
    }
}
