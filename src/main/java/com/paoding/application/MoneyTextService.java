package com.paoding.application;

import com.paoding.RmbUpper;
import org.springframework.stereotype.Service;

@Service
public class MoneyTextService implements MoneyTextUseCase {
    @Override public String toUpper(int amount) { return RmbUpper.of(amount); }
}
