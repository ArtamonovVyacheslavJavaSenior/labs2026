package com.example.lab4.controller;

import com.example.lab4.exception.UnsupportedCodeException;
import com.example.lab4.exception.ValidationFailedException;
import com.example.lab4.model.Codes;
import com.example.lab4.model.ErrorCodes;
import com.example.lab4.model.ErrorMessages;
import com.example.lab4.model.Request;
import com.example.lab4.model.Response;
import com.example.lab4.service.ModifyResponseService;
import com.example.lab4.service.ValidationService;
import com.example.lab4.util.DateTimeUtil;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;
import java.util.Date;

@Slf4j
@RestController
public class MyController {

    private final ValidationService validationService;
    private final ModifyResponseService modifyResponseService;

    public MyController(ValidationService validationService,
                        @Qualifier("ModifySystemTimeResponseService") ModifyResponseService modifyResponseService) {
        this.validationService = validationService;
        this.modifyResponseService = modifyResponseService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request,
                                             BindingResult bindingResult) {

        log.info("Сервис 2 получил модифицированный request: {}", request);
        logTimeDifference(request);

        Response response = Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()))
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();
        log.info("Сформирован response: {}", response);

        try {
            validationService.isValid(bindingResult);
            if ("123".equals(request.getUid())) {
                throw new UnsupportedCodeException("uid равен 123");
            }
        } catch (UnsupportedCodeException e) {
            log.error("Не поддерживаемая ошибка: {}", e.getMessage(), e);
            return failed(request, ErrorCodes.UNSUPPORTED_EXCEPTION, ErrorMessages.UNSUPPORTED,
                    HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ValidationFailedException e) {
            log.error("Ошибка валидации: {}", e.getMessage(), e);
            return failed(request, ErrorCodes.VALIDATION_EXCEPTION, ErrorMessages.VALIDATION,
                    HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            log.error("Произошла непредвиденная ошибка: {}", e.getMessage(), e);
            return failed(request, ErrorCodes.UNKNOWN_EXCEPTION, ErrorMessages.UNKNOWN,
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }

        modifyResponseService.modify(response);

        log.info("Возвращаемый response: {}", response);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    private void logTimeDifference(Request request) {
        try {
            Date service1Time = DateTimeUtil.getCustomFormat().parse(request.getSystemTime());
            long diff = System.currentTimeMillis() - service1Time.getTime();
            log.info("Время от получения request Сервисом 1 до получения Сервисом 2: {} мс", diff);
        } catch (ParseException e) {
            log.error("Не удалось разобрать systemTime из request: {}", request.getSystemTime());
        }
    }

    private ResponseEntity<Response> failed(Request request,
                                            ErrorCodes errorCode,
                                            ErrorMessages errorMessage,
                                            HttpStatus status) {
        Response response = Response.builder()
                .uid(request != null ? request.getUid() : "")
                .operationUid(request != null ? request.getOperationUid() : "")
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()))
                .code(Codes.FAILED)
                .errorCode(errorCode)
                .errorMessage(errorMessage)
                .build();
        return new ResponseEntity<>(response, status);
    }
}
