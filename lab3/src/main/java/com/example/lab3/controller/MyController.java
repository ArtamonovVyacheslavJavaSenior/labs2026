package com.example.lab3.controller;

import com.example.lab3.exception.UnsupportedCodeException;
import com.example.lab3.exception.ValidationFailedException;
import com.example.lab3.model.Codes;
import com.example.lab3.model.ErrorCodes;
import com.example.lab3.model.ErrorMessages;
import com.example.lab3.model.Request;
import com.example.lab3.model.Response;
import com.example.lab3.service.ModifyRequestService;
import com.example.lab3.service.ModifyResponseService;
import com.example.lab3.service.ValidationService;
import com.example.lab3.util.DateTimeUtil;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@Slf4j
@RestController
public class MyController {

    private final ValidationService validationService;
    private final ModifyResponseService modifyResponseService;
    private final ModifyRequestService modifySourceRequestService;
    private final ModifyRequestService modifySystemTimeRequestService;

    public MyController(ValidationService validationService,
                        @Qualifier("ModifySystemTimeResponseService") ModifyResponseService modifyResponseService,
                        @Qualifier("ModifySourceRequestService") ModifyRequestService modifySourceRequestService,
                        @Qualifier("ModifySystemTimeRequestService") ModifyRequestService modifySystemTimeRequestService) {
        this.validationService = validationService;
        this.modifyResponseService = modifyResponseService;
        this.modifySourceRequestService = modifySourceRequestService;
        this.modifySystemTimeRequestService = modifySystemTimeRequestService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request,
                                             BindingResult bindingResult) {

        log.info("Получен request: {}", request);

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
        modifySourceRequestService.modify(request);
        modifySystemTimeRequestService.modify(request);

        log.info("Возвращаемый response: {}", response);
        return new ResponseEntity<>(response, HttpStatus.OK);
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
