package com.example.lab3.service;

import com.example.lab3.model.Request;
import com.example.lab3.util.DateTimeUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Date;

@Slf4j
@Service
@Qualifier("ModifySystemTimeRequestService")
public class ModifySystemTimeRequestService implements ModifyRequestService {

    private static final String SERVICE_2_URL = "http://localhost:8084/feedback";

    @Override
    public void modify(Request request) {
        request.setSystemTime(DateTimeUtil.getCustomFormat().format(new Date()));
        log.info("Изменен systemTime в request: {}", request.getSystemTime());

        HttpEntity<Request> httpEntity = new HttpEntity<>(request);
        try {
            new RestTemplate().exchange(SERVICE_2_URL,
                    HttpMethod.POST,
                    httpEntity,
                    new ParameterizedTypeReference<Object>() {
                    });
            log.info("Модифицированный request отправлен в Сервис 2");
        } catch (org.springframework.web.client.RestClientException e) {
            log.error("Не удалось переслать request в Сервис 2 ({}): {}", SERVICE_2_URL, e.getMessage());
        }
    }
}
