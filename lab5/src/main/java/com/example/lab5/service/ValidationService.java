package com.example.lab5.service;

import com.example.lab5.exception.ValidationFailedException;
import org.springframework.validation.BindingResult;

public interface ValidationService {

    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}
