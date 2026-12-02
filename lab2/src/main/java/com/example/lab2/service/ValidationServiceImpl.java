package com.example.lab2.service;

import org.springframework.stereotype.Service;

@Service
public class ValidationServiceImpl implements ValidationService {

    @Override
    public boolean isValid(Integer communicationId) {
        return communicationId != null
                && communicationId >= 1
                && communicationId <= 100000;
    }
}
