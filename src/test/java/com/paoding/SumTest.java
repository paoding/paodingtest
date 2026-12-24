package com.paoding;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("1 到 n 求和")
class SumTest {

    @Test
    @DisplayName("n = 100 时两种实现都等于 5050")
    void testSumWhenNIs100() {
        int n = 100;
        long expected = 5050L;

        long byFormula = Sum.byFormula(n);
        long byLoop = Sum.byLoop(n);

        System.out.printf("n = %d%n", n);
        System.out.printf("公式实现: %s = %d%n", Sum.expression(n), byFormula);
        System.out.printf("循环实现: %s = %d%n", Sum.expression(n), byLoop);

        assertAll(
                () -> assertEquals(expected, byFormula, "公式实现结果不符"),
                () -> assertEquals(expected, byLoop, "循环实现结果不符"),
                () -> assertEquals(byFormula, byLoop, "两种实现结果不一致")
        );
    }

    @ParameterizedTest(name = "n = {0} -> {1}")
    @CsvSource({
            "0,  0",
            "1,  1",
            "10, 55",
            "100, 5050",
            "1000, 500500"
    })
    @DisplayName("边界与常用取值")
    void testSumForVariousInputs(int n, long expected) {
        assertAll(
                () -> assertEquals(expected, Sum.byFormula(n)),
                () -> assertEquals(expected, Sum.byLoop(n))
        );
    }

    @Test
    @DisplayName("负数入参应抛 IllegalArgumentException")
    void testNegativeInput() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> Sum.byFormula(-1)),
                () -> assertThrows(IllegalArgumentException.class, () -> Sum.byLoop(-1))
        );
    }

    @Test
    @DisplayName("展开式：短序列逐个列出，长序列省略中间")
    void testExpression() {
        assertAll(
                () -> assertEquals("0", Sum.expression(0)),
                () -> assertEquals("1", Sum.expression(1)),
                () -> assertEquals("1 + 2 + 3", Sum.expression(3)),
                () -> assertEquals("1 + 2 + 3 + ... + 100", Sum.expression(100))
        );
    }
}
