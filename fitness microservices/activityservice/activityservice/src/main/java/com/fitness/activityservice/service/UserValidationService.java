package com.fitness.activityservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor
public class UserValidationService {

    private final WebClient userServiceWebClient;

    public boolean validateUser(String userId) {
        try {
            Boolean isValid = userServiceWebClient.get()
                    .uri("/api/users/{userId}/validate", userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

            return isValid != null && isValid;

        } catch (WebClientResponseException e) {
            HttpStatusCode statusCode = e.getStatusCode();

            if (statusCode.is4xxClientError()) {
                if (statusCode.value() == 404) {
                    throw new RuntimeException("User not found: " + userId);
                } else if (statusCode.value() == 400) {
                    throw new RuntimeException("Invalid request: " + userId);
                }
            }
            throw new RuntimeException("User service error: " + e.getMessage());

        } catch (Exception e) {
            throw new RuntimeException("Connection error or timeout: " + e.getMessage());
        }
    }
}
