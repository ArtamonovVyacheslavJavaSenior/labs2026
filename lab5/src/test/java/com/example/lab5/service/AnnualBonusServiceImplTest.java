package com.example.lab5.service;

import com.example.lab5.model.Positions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class AnnualBonusServiceImplTest {

    private final AnnualBonusServiceImpl annualBonusService = new AnnualBonusServiceImpl();

    @Test
    void calculate() {
        // given
        Positions position = Positions.HR;
        double bonus = 2.0;
        int workDays = 243;
        double salary = 100000.00;
        int daysInYear = LocalDate.now().lengthOfYear();

        // when
        double result = annualBonusService.calculate(position, salary, bonus, workDays);

        // then
        double expected = salary * bonus * daysInYear * position.getPositionCoefficient() / workDays;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateQuarterlyBonusForManager() {
        // given
        Positions position = Positions.TL;
        double salary = 100000.00;
        double bonus = 2.0;
        int workDays = 243;
        int daysInYear = LocalDate.now().lengthOfYear();

        // when
        double result = annualBonusService.calculateQuarterlyBonus(position, salary, bonus, workDays);

        // then
        double expected = salary * bonus * (daysInYear / 4.0) * position.getPositionCoefficient() / workDays;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateQuarterlyBonusThrowsForNonManager() {
        // given
        Positions position = Positions.DEV;
        double salary = 100000.00;
        double bonus = 2.0;
        int workDays = 243;

        // then
        assertThatThrownBy(() ->
                annualBonusService.calculateQuarterlyBonus(position, salary, bonus, workDays))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("только для управленцев");
    }
}
