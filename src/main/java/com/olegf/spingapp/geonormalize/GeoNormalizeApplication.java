package com.olegf.spingapp.geonormalize;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GeoNormalizeApplication {

    public static void main(String[] args) {
        SpringApplication.run(GeoNormalizeApplication.class, args);
    }

}

