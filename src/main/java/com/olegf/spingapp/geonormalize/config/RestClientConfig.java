package com.olegf.spingapp.geonormalize.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration(proxyBeanMethods = false)
public class RestClientConfig {
    @Bean("aiRestClient")
    public RestClient aiRestClient() {
        return RestClient.builder().build();
    }

    @Bean("webRestClient")
    public RestClient webRestClient() {
        return RestClient.builder().build();
    }
}
