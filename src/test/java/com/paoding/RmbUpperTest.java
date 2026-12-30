package com.paoding;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("人民币金额大写转换")
class RmbUpperTest {

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "0,          零元整",
            "1,          壹元整",
            "5,          伍元整",
            "10,         壹拾元整",
            "11,         壹拾壹元整",
            "20,         贰拾元整",
            "100,        壹佰元整",
            "101,        壹佰零壹元整",
            "110,        壹佰壹拾元整",
            "1000,       壹仟元整",
            "1001,       壹仟零壹元整",
            "1010,       壹仟零壹拾元整",
            "1100,       壹仟壹佰元整",
            "10000,      壹万元整",
            "10001,      壹万零壹元整",
            "10086,      壹万零捌拾陆元整",
            "100000,     壹拾万元整",
            "1000000,    壹佰万元整",
            "10000000,   壹仟万元整",
            "100000000,  壹亿元整",
            "100000001,  壹亿零壹元整",
            "100010000,  壹亿零壹万元整",
            "100008000,  壹亿零捌仟元整",
            "100000100,  壹亿零壹佰元整",
            "123456789,  壹亿贰仟叁佰肆拾伍万陆仟柒佰捌拾玖元整"
    })
    @DisplayName("常用金额与零的读法")
    void testOfVariousAmounts(int amount, String expected) {
        assertEquals(expected, RmbUpper.of(amount));
    }

    @Test
    @DisplayName("int 上界：2147483647")
    void testMaxInt() {
        assertEquals("贰拾壹亿肆仟柒佰肆拾捌万叁仟陆佰肆拾柒元整", RmbUpper.of(Integer.MAX_VALUE));
    }

    @Test
    @DisplayName("负数入参应抛 IllegalArgumentException")
    void testNegativeAmount() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> RmbUpper.of(-1)),
                () -> assertThrows(IllegalArgumentException.class, () -> RmbUpper.of(Integer.MIN_VALUE))
        );
    }
}
