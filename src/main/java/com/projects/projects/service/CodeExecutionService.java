package com.projects.projects.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class CodeExecutionService {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String API_URL = "https://api.onlinecompiler.io/api/run-code-sync/";
    private final String API_KEY = "fde8e13bc621e38c0c86ad8f43befcab"; // 🔥 replace this

    public Map<String, Object> execute(String code, String language, String input) {

        Map<String, Object> request = new HashMap<>();
        request.put("compiler", mapLanguage(language));
        request.put("code", code);
        request.put("input", input);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", API_KEY);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(API_URL, entity, Map.class);

        return response.getBody();
    }

    private String mapLanguage(String lang) {
        return switch (lang.toLowerCase()) {
            case "java" -> "openjdk-25";
            case "python" -> "python-3.14";
            case "cpp" -> "g++-15";
            default -> throw new RuntimeException("Unsupported language");
        };
    }
}