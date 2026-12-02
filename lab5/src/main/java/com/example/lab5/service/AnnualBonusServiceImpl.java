package com.example.lab5.service;

import com.example.lab5.model.Positions;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {

    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays) {
        int daysInYear = getDaysInYear();
        return salary * bonus * daysInYear * positions.getPositionCoefficient() / workDays;
    }

    @Override
    public double calculateQuarterlyBonus(Positions positions, double salary, double bonus, int workDays) {
        if (!positions.isManager()) {
            throw new IllegalArgumentException(
                    "Квартальная премия рассчитывается только для управленцев, позиция "
                            + positions + " не является управленческой");
        }
        int daysInYear = getDaysInYear();
        return salary * bonus * (daysInYear / 4.0) * positions.getPositionCoefficient() / workDays;
    }

    /**
     * Количество дней в текущем году: 366 для високосного года, 365 для обычного.
     */
    private int getDaysInYear() {
        return LocalDate.now().lengthOfYear();
    }
}
