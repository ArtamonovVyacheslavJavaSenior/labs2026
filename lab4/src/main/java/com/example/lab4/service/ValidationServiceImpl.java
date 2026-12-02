package com.example.lab4.service;

import com.example.lab4.exception.ValidationFailedException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

@Slf4j
@Service
public class ValidationServiceImpl implements ValidationService {

    @Override
    public void isValid(BindingResult bindingResult) throws ValidationFailedException {
        if (bindingResult.hasErrors()) {
            String details = bindingResult.getAllErrors().stream()
                    .map(error -> error.getDefaultMessage())
                    .collect(java.util.stream.Collectors.joining("; "));
            log.error("Request не прошел валидацию, ошибки bindingResult: {}", details);
            throw new ValidationFailedException("Ошибка валидации: " + details);
        }
        log.info("Request прошел валидацию успешно");
    }
}
