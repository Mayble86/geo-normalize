package com.olegf.spingapp.geonormalize.web.controller;

import com.olegf.spingapp.geonormalize.ai.service.AiService;
import com.olegf.spingapp.geonormalize.web.dto.GeoInput;
import com.olegf.spingapp.geonormalize.web.dto.GeoOutput;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequiredArgsConstructor
public class GeoController {
    private final AiService aiService;

    @PostMapping("/convert-address")
    public GeoOutput convertAddress(@RequestBody GeoInput input) {
        return aiService.convertToFias(input);
    }
}
