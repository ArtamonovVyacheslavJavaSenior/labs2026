package com.example.lab5.controller;

import com.example.lab5.exception.UnsupportedCodeException;
import com.example.lab5.exception.ValidationFailedException;
import com.example.lab5.model.Codes;
import com.example.lab5.model.ErrorCodes;
import com.example.lab5.model.ErrorMessages;
import com.example.lab5.model.Request;
import com.example.lab5.model.Response;
import com.example.lab5.service.AnnualBonusService;
import com.example.lab5.service.ModifyRequestService;
import com.example.lab5.service.ModifyResponseService;
import com.example.lab5.service.ValidationService;
import com.example.lab5.util.DateTimeUtil;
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
    private final AnnualBonusService annualBonusService;

    public MyController(ValidationService validationService,
                        @Qualifier("ModifySystemTimeResponseService") ModifyResponseService modifyResponseService,
                        @Qualifier("ModifySourceRequestService") ModifyRequestService modifySourceRequestService,
                        @Qualifier("ModifySystemTimeRequestService") ModifyRequestService modifySystemTimeRequestService,
                        AnnualBonusService annualBonusService) {
        this.validationService = validationService;
        this.modifyResponseService = modifyResponseService;
        this.modifySourceRequestService = modifySourceRequestService;
        this.modifySystemTimeRequestService = modifySystemTimeRequestService;
        this.annualBonusService = annualBonusService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request,
                                             BindingResult bindingResult) {

        log.info("Получен request: {}", request);

        try {
            validationService.isValid(bindingResult);
            checkUnsupportedUid(request);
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

        Response response = buildSuccessResponse(request);
        log.info("Сформирован response: {}", response);

        modifyResponseService.modify(response);
        modifySourceRequestService.modify(request);
        modifySystemTimeRequestService.modify(request);

        log.info("Возвращаемый response: {}", response);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    private void checkUnsupportedUid(Request request) throws UnsupportedCodeException {
        if ("123".equals(request.getUid())) {
            throw new UnsupportedCodeException("uid равен 123");
        }
    }

    private Response buildSuccessResponse(Request request) {
        double annualBonus = annualBonusService.calculate(
                request.getPosition(),
                request.getSalary(),
                request.getBonus(),
                request.getWorkDays());
        return Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(DateTimeUtil.getCustomFormat().format(new Date()))
                .code(Codes.SUCCESS)
                .annualBonus(annualBonus)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();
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
