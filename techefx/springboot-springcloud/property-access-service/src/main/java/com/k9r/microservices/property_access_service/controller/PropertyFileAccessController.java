package com.k9r.microservices.property_access_service.controller;

import com.k9r.microservices.property_access_service.beans.PropertyAccessBean;
import com.k9r.microservices.property_access_service.beans.PropertyAccessValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/access")
public class PropertyFileAccessController {

    @Autowired
    private PropertyAccessBean propertyAccessBean;

    @Value("${spring.application.url}")
    private String baseUrl;

    @GetMapping("accessPropertyFile")
    public PropertyAccessValue accessPropertyFile() {
        refreshActuator();
        return new PropertyAccessValue(propertyAccessBean.getName(),
                propertyAccessBean.getDescription());
    }

    private void refreshActuator() {
        RestTemplate restTemplate = new RestTemplate();
        String url = baseUrl + "/actuator/refresh";
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Content-Type", "application/json");
        HttpEntity httpEntity = new HttpEntity(httpHeaders);
        ResponseEntity<String> results = restTemplate.postForEntity(url, httpEntity, String.class);


    }
}
