package com.paoding.application;

public interface TranslationUseCase {
    String AUTO = "auto";
    String ZH_EN = "zh-en";
    String EN_ZH = "en-zh";

    String translate(String text, String direction);
    String resolveDirection(String text, String direction);
    String translateZhToEn(String text);
    String translateEnToZh(String text);
}
