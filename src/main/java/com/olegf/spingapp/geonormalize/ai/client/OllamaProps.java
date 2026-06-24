package com.olegf.spingapp.geonormalize.ai.client;

import com.olegf.spingapp.geonormalize.config.OllamaClientProps;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;

@Data
@ConfigurationProperties(prefix = "ollama")
public class OllamaProps {
    @NestedConfigurationProperty
    private OllamaClientProps client;
}
