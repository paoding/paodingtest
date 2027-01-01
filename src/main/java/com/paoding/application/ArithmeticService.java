package com.paoding.application;

import com.paoding.Subtract;
import com.paoding.Sum;
import org.springframework.stereotype.Service;

@Service
public class ArithmeticService implements ArithmeticUseCase {
    @Override public long sumToN(int n) { return Sum.byFormula(n); }
    @Override public long subtract(int a, int b) { return Subtract.subtract(a, b); }
}
