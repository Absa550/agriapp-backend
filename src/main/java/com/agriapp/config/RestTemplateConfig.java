package com.agriapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();

        // Timeout de connexion (30 secondes)
        factory.setConnectTimeout(Duration.ofSeconds(30));

        // Timeout de lecture (30 secondes)
        factory.setReadTimeout(Duration.ofSeconds(30));

        return new RestTemplate(factory);
    }
}