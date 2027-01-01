package com.paoding.controller;

import com.paoding.application.TextMetricsUseCase;
import com.paoding.controller.dto.CharacterCountResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(produces = "application/json;charset=UTF-8")
public class TextMetricsController {
    private final TextMetricsUseCase metrics;
    public TextMetricsController(TextMetricsUseCase metrics) { this.metrics = metrics; }
    @GetMapping("/api/character-count") public CharacterCountResponse count(@RequestParam String text) { return new CharacterCountResponse(text, metrics.countCharacters(text)); }
}
