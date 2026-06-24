package com.olegf.spingapp.geonormalize.web.dto;

import com.fasterxml.jackson.databind.ObjectMapper;

public record GeoOutput(
        String country,
        String region,
        String city,
        String street,
        String buildingNumber,
        String flat
) {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static GeoOutput example() {
        return new GeoOutput(
                "Russia",
                "Moscow",
                "Moscow",
                "Lenina",
                "12a",
                "134/1"
        );
    }

    public static String structure() {
        try {
            return objectMapper.writeValueAsString(GeoOutput.example());
        } catch (Exception e) {
            throw new RuntimeException("Не удалось сгенерировать JSON-схему", e);
        }
    }
}
