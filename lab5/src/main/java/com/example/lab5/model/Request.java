package com.example.lab5.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Request {

    /**
     * Уникальный идентификатор сообщения
     */
    @NotBlank(message = "uid обязательно")
    @Size(max = 32, message = "uid не более 32 символов")
    private String uid;

    /**
     * Уникальный идентификатор операции
     */
    @NotBlank(message = "operationUid обязательно")
    @Size(max = 32, message = "operationUid не более 32 символов")
    private String operationUid;

    /**
     * Название системы, от которой пришел request
     */
    private Systems systemName;

    /**
     * Время формирования сообщения в системе-источнике
     */
    @NotBlank(message = "systemTime обязательно")
    private String systemTime;

    /**
     * Источник сообщения
     */
    private String source;

    /**
     * Должность сотрудника
     */
    @NotNull(message = "position обязательна")
    private Positions position;

    /**
     * Оклад сотрудника
     */
    @NotNull(message = "salary обязателен")
    @Min(value = 1, message = "salary минимум 1")
    private Double salary;

    /**
     * Размер премии в долях оклада
     */
    @NotNull(message = "bonus обязателен")
    @Min(value = 0, message = "bonus минимум 0")
    private Double bonus;

    /**
     * Количество отработанных дней
     */
    @NotNull(message = "workDays обязательны")
    @Min(value = 1, message = "workDays минимум 1")
    private Integer workDays;

    /**
     * Идентификатор коммуникации
     */
    @NotNull(message = "communicationId обязательно")
    @Min(value = 1, message = "communicationId минимум 1")
    @Max(value = 100000, message = "communicationId максимум 100000")
    private Integer communicationId;

    /**
     * Идентификатор шаблона
     */
    private Integer templateId;

    /**
     * Код продукта
     */
    private Integer productCode;

    /**
     * Sms-код
     */
    private Integer smsCode;

    @Override
    public String toString() {
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemName='" + systemName + '\'' +
                ", systemTime='" + systemTime + '\'' +
                ", source='" + source + '\'' +
                ", position=" + position +
                ", salary=" + salary +
                ", bonus=" + bonus +
                ", workDays=" + workDays +
                ", communicationId=" + communicationId +
                ", templateId=" + templateId +
                ", productCode=" + productCode +
                ", smsCode=" + smsCode +
                '}';
    }
}
