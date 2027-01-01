package com.paoding.service;

import com.paoding.application.ArithmeticService;
import com.paoding.application.MoneyTextService;
import com.paoding.application.SortingService;
import com.paoding.application.TextMetricsService;
import com.paoding.application.TranslationService;
import com.paoding.application.TranslationUseCase;
import com.paoding.translation.TranslatorEngine;

/**
 * Legacy compatibility facade. New HTTP adapters depend on focused application interfaces.
 * Existing callers can migrate incrementally without changing behavior.
 */
@Deprecated
public class SortService {
    public static final String ORDER_ASC = SortingService.ORDER_ASC;
    public static final String ORDER_DESC = SortingService.ORDER_DESC;
    public static final String TRANSLATION_AUTO = TranslationUseCase.AUTO;
    public static final String TRANSLATION_ZH_EN = TranslationUseCase.ZH_EN;
    public static final String TRANSLATION_EN_ZH = TranslationUseCase.EN_ZH;

    private final SortingService sorting = new SortingService();
    private final ArithmeticService arithmetic = new ArithmeticService();
    private final MoneyTextService money = new MoneyTextService();
    private final TextMetricsService metrics = new TextMetricsService();
    private final TranslationService translation = new TranslationService(new TranslatorEngine());

    public int[] sort(int[] numbers, String order) { return sorting.sort(numbers, order); }
    public long sumToN(int n) { return arithmetic.sumToN(n); }
    public String rmbUpper(int amount) { return money.toUpper(amount); }
    public long subtract(int a, int b) { return arithmetic.subtract(a, b); }
    public int countCharacters(String text) { return metrics.countCharacters(text); }
    public String translate(String text) { return translation.translate(text, TRANSLATION_AUTO); }
    public String translate(String text, String direction) { return translation.translate(text, direction); }
    public String translateZhToEn(String text) { return translation.translateZhToEn(text); }
    public String translateEnToZh(String text) { return translation.translateEnToZh(text); }
    public String resolveTranslationDirection(String text, String direction) { return translation.resolveDirection(text, direction); }
}
