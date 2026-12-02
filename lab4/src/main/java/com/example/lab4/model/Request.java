package com.example.lab4.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Request {

    @NotBlank(message = "uid обязательно")
    @Size(max = 32, message = "uid не более 32 символов")
    private String uid;

    @NotBlank(message = "operationUid обязательно")
    @Size(max = 32, message = "operationUid не более 32 символов")
    private String operationUid;

    private Systems systemName;

    @NotBlank(message = "systemTime обязательно")
    private String systemTime;

    private String source;

    @NotNull(message = "communicationId обязательно")
    @Min(value = 1, message = "communicationId минимум 1")
    @Max(value = 100000, message = "communicationId максимум 100000")
    private Integer communicationId;

    private Integer templateId;
    private Integer productCode;
    private Integer smsCode;

    @Override
    public String toString() {
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemName='" + systemName + '\'' +
                ", systemTime='" + systemTime + '\'' +
                ", source='" + source + '\'' +
                ", communicationId=" + communicationId +
                ", templateId=" + templateId +
                ", productCode=" + productCode +
                ", smsCode=" + smsCode +
                '}';
    }
}
