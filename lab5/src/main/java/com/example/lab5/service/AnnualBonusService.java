package com.example.lab5.service;

import com.example.lab5.model.Positions;

public interface AnnualBonusService {

    double calculate(Positions positions, double salary, double bonus, int workDays);

    double calculateQuarterlyBonus(Positions positions, double salary, double bonus, int workDays);
}
