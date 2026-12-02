package com.example.lab4.service;

import com.example.lab4.exception.ValidationFailedException;
import org.springframework.validation.BindingResult;

public interface ValidationService {

    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}
