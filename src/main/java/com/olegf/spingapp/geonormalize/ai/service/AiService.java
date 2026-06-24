package com.olegf.spingapp.geonormalize.ai.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.olegf.spingapp.geonormalize.ai.client.OllamaClient;
import com.olegf.spingapp.geonormalize.web.dto.GeoInput;
import com.olegf.spingapp.geonormalize.web.dto.GeoOutput;
import com.olegf.spingapp.geonormalize.web.service.WebSearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class AiService {
    private final OllamaClient client;
    private final ObjectMapper objectMapper;

    private String prettifyInput(String rawInput) {
         String prompt = """
                U need to fix all the language mistakes inside this input.
                Input: "%s"
                """.formatted(rawInput);

         return client.chat(prompt).get("response").asText();
    }

    public GeoOutput convertToFias(GeoInput input) {
        String rawPrompt = createFiasPrompt(input.data());

        log.info(rawPrompt);

        JsonNode modelResponse = client.chat(rawPrompt);
        log.info(modelResponse.toPrettyString());

        try {
            String rawJson = modelResponse.get("message").get("content").asText();

            return objectMapper.readValue(rawJson, GeoOutput.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI response", e);
        }
    }

    private String createFiasPrompt(String input) {
        return """
                You are an address parser.
                
                Extract address components from user input.
                
                Rules:
                
                * Return ONLY valid JSON
                * Do not use markdown
                * Do not add explanations
                * Correct obvious spelling mistakes in Russian city and street names
                * Expand common abbreviations:
                  "ул" -> "улица"
                  "д" -> "дом"
                  "кв" -> "квартира"
                  "пр" -> "проспект"
                * Normalize address components
                * Do not invent addresses that cannot be inferred from input
                * Keep the original value only if correction is impossible
                * If you dont know or input have some mistakes, you need to correct it, use google maps or just google
                * Response should be in the same language
                
                JSON schema:
                {
                "country": "string",
                "region": "string",
                "city": "string",
                "street": "string",
                "buildingNumber": "string",
                "flat": "string"
                }
                
                Examples:
                
                Input:
                "Чилябинск ул лисапаркавая д 23 кв 14"
                
                Output:
                {
                "country":"Россия",
                "region":"Челябинская область",
                "city":"Челябинск",
                "street":"улица Лесопарковая",
                "buildingNumber":"23",
                "flat":"14"
                }
                
                
                Input:
                "Мск ленинский пр 12 кв 5"
                
                Output:
                {
                "country":"Россия",
                "region":"Москва",
                "city":"Москва",
                "street":"Ленинский проспект",
                "buildingNumber":"12",
                "flat":"5"
                }
                
                User input: %s
                """.formatted(input);
    }
}
