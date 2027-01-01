package com.paoding.translation;

import com.paoding.Translator;
import org.springframework.stereotype.Component;

/** Adapter around the current offline translator. A different dictionary or engine can replace it. */
@Component
public class TranslatorEngine implements TranslationEngine {
    @Override public String translate(String text, String direction) { return Translator.translate(text, direction); }
    @Override public String resolveDirection(String text, String direction) { return Translator.resolveDirection(text, direction); }
    @Override public String translateZhToEn(String text) { return Translator.translateZhToEn(text); }
    @Override public String translateEnToZh(String text) { return Translator.translateEnToZh(text); }
}
