package com.paoding.translation;

public interface TranslationEngine {
    String translate(String text, String direction);
    String resolveDirection(String text, String direction);
    String translateZhToEn(String text);
    String translateEnToZh(String text);
}
