package com.example.helloworld.controller;

import com.example.helloworld.exception.UnsupportedCodeException;
import com.example.helloworld.exception.ValidationFailedException;
import com.example.helloworld.model.Request;
import com.example.helloworld.model.Response;
import com.example.helloworld.service.ValidationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@RestController
public class MyController {

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

    private final ValidationService validationService;

    public MyController(ValidationService validationService) {
        this.validationService = validationService;
    }

    @PostMapping("/feedback")
    public Response feedback(@Valid @RequestBody Request request) {
        try {
            if (!validationService.isValid(request.getCommunicationId())) {
                throw new ValidationFailedException("communicationId вне диапазона 1..100000");
            }
            if ("123".equals(request.getUid())) {
                throw new UnsupportedCodeException("uid равен 123");
            }
            return success(request);
        } catch (UnsupportedCodeException e) {
            return failed(request, "UnsupportedCodeException", "Не поддерживаемая ошибка");
        } catch (ValidationFailedException e) {
            return failed(request, "ValidationException", "Ошибка валидации");
        } catch (Exception e) {
            return failed(request, "UnknownException", "Произошла непредвиденная ошибка");
        }
    }

    private Response success(Request request) {
        return Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(LocalDateTime.now(ZoneOffset.UTC).format(TIME_FORMAT))
                .code("success")
                .errorCode("")
                .errorMessage("")
                .build();
    }

    private Response failed(Request request, String errorCode, String errorMessage) {
        return Response.builder()
                .uid(request != null ? request.getUid() : "")
                .operationUid(request != null ? request.getOperationUid() : "")
                .systemTime(LocalDateTime.now(ZoneOffset.UTC).format(TIME_FORMAT))
                .code("failed")
                .errorCode(errorCode)
                .errorMessage(errorMessage)
                .build();
    }
}
