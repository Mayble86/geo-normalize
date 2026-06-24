package com.olegf.spingapp.geonormalize.web.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Component
public class WebSearchService {
    private static final String BASE_URL =
            "https://api.geoapify.com/v1/geocode/search";
    private static final String API_KEY =
            "b6617b3682b044c68702f455657e0bc3";

    private final RestClient restClient;

    private WebSearchService(
            @Autowired
            @Qualifier("webRestClient")
            RestClient restClient
    ) {
        this.restClient = restClient;
    }

    public String search(String query) {

        String url = UriComponentsBuilder
                .fromHttpUrl(BASE_URL)
                .queryParam("text", query)
                .queryParam("format", "json")
                .queryParam("limit", 5)
                .queryParam("apiKey", API_KEY)
                .encode()
                .toUriString();

        log.info("Searching for: {}", url);

        return restClient.get()
                .uri(url)
                .header("User", "geo-normalize")
                .header("Accept", "application/json")
                .retrieve()
                .body(String.class);
        }
}
