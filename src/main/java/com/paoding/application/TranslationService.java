package com.paoding.application;

import com.paoding.translation.TranslationEngine;
import org.springframework.stereotype.Service;

@Service
public class TranslationService implements TranslationUseCase {
    private final TranslationEngine engine;
    public TranslationService(TranslationEngine engine) { this.engine = engine; }
    @Override public String translate(String text, String direction) { return engine.translate(text, direction); }
    @Override public String resolveDirection(String text, String direction) { return engine.resolveDirection(text, direction); }
    @Override public String translateZhToEn(String text) { return engine.translateZhToEn(text); }
    @Override public String translateEnToZh(String text) { return engine.translateEnToZh(text); }
}
