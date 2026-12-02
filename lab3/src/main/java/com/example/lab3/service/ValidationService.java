package com.example.lab3.service;

import com.example.lab3.exception.ValidationFailedException;
import org.springframework.validation.BindingResult;

public interface ValidationService {

    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}
