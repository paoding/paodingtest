package com.paoding.controller;

import com.paoding.application.TranslationUseCase;
import com.paoding.controller.dto.TranslationResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(produces = "application/json;charset=UTF-8")
public class TranslationController {
    private final TranslationUseCase translation;
    public TranslationController(TranslationUseCase translation) { this.translation = translation; }
    @GetMapping("/api/translate")
    public TranslationResponse translate(@RequestParam String text,
            @RequestParam(defaultValue = TranslationUseCase.AUTO) String direction) {
        String resolved = translation.resolveDirection(text, direction);
        String result = TranslationUseCase.ZH_EN.equals(resolved)
                ? translation.translateZhToEn(text) : translation.translateEnToZh(text);
        return new TranslationResponse(text, resolved, result);
    }
}
