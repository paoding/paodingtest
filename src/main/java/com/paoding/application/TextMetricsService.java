package com.paoding.application;

import org.springframework.stereotype.Service;

@Service
public class TextMetricsService implements TextMetricsUseCase {
    @Override
    public int countCharacters(String text) {
        if (text == null || text.isEmpty()) throw new IllegalArgumentException("text 不能为空");
        return text.codePointCount(0, text.length());
    }
}
