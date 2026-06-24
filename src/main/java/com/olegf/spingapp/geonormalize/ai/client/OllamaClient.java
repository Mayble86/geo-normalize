package com.olegf.spingapp.geonormalize.ai.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

record OllamaChatRequest(
        String model,
        List<Message> messages,
        JsonNode format,
        List<JsonNode> tools,
        Options options
) {}

record Message(
        String role,
        String content
) {}

record Options(
        double temperature
) {}

@Component
public class OllamaClient {
    private static final String BASE_URL = "http://localhost:11434/api";
    private static final String GENERATE_PATH = "/chat";

    private final OllamaProps props;
    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    private OllamaClient(
            @Autowired
            @Qualifier("aiRestClient")
            RestClient restClient,
            @Autowired
            OllamaProps props,
            @Autowired
            ObjectMapper objectMapper
    ) {
        this.restClient = restClient;
        this.props = props;
        this.objectMapper = objectMapper;
    }

    public JsonNode chat(String prompt) {

        ObjectNode request = objectMapper.createObjectNode();

        request.put("model", props.getClient().getModel());
        request.put("stream", false);

        ObjectNode options = request.putObject("options");
        options.put("temperature", props.getClient().getTemperature());

        request.putArray("messages")
                .addObject()
                .put("role", "system")
                .put("content",
                        """
                            You are an expert Russian address normalization system.
                                
                            Your task is to correct spelling mistakes in Russian addresses,
                            normalize abbreviations and return structured JSON.
                                
                            Always try to correct obvious mistakes in city and street names.
                            Return ONLY valid JSON.
                        """
                );

        request.withArray("messages")
                .addObject()
                .put("role", "user")
                .put("content", prompt);

        return restClient.post()
                .uri(
                        UriComponentsBuilder
                                .fromUriString(BASE_URL)
                                .path(GENERATE_PATH)
                                .build()
                                .toUriString()
                )
                .body(request)
                .retrieve()
                .body(JsonNode.class);
    }

}