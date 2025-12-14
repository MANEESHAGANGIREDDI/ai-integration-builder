package com.cloudeagle.integrationbuilder.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class GenericApiService {

    private static final Logger log =
            LoggerFactory.getLogger(GenericApiService.class);

    private final RestTemplate restTemplate = new RestTemplate();

    public String callExternalApi(String url, String apiKey) {

        log.info("Calling external API: {}", url);

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(apiKey);

            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            entity,
                            String.class
                    );

            log.info("API call successful");
            return response.getBody();

        } catch (HttpClientErrorException e) {
            log.error("Client error while calling API: {}", e.getStatusCode());
            return "Client Error: " + e.getStatusCode();
        } catch (Exception e) {
            log.error("Server error while calling API", e);
            return "Server Error";
        }
    }
}
