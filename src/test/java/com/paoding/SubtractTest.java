package com.paoding;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("两个整数相减")
class SubtractTest {

    @ParameterizedTest(name = "{0} - {1} = {2}")
    @CsvSource({
            "10, 3, 7",
            "3, 10, -7",
            "0, 0, 0",
            "-5, -8, 3",
            "2147483647, -2147483648, 4294967295"
    })
    @DisplayName("常用值、负数与 int 边界")
    void testSubtract(int a, int b, long expected) {
        assertEquals(expected, Subtract.subtract(a, b));
    }
}
