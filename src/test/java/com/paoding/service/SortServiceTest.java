package com.paoding.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("数组排序、求和与相减 Service")
class SortServiceTest {

    private final SortService sortService = new SortService();

    @Test
    @DisplayName("升序排序")
    void testSortAsc() {
        assertArrayEquals(new int[]{1, 3, 5, 8}, sortService.sort(new int[]{5, 3, 8, 1}, "asc"));
    }

    @Test
    @DisplayName("降序排序")
    void testSortDesc() {
        assertArrayEquals(new int[]{8, 5, 3, 1}, sortService.sort(new int[]{5, 3, 8, 1}, "desc"));
    }

    @Test
    @DisplayName("空数组与单元素数组")
    void testEmptyAndSingle() {
        assertAll(
                () -> assertArrayEquals(new int[]{}, sortService.sort(new int[]{}, "asc")),
                () -> assertArrayEquals(new int[]{42}, sortService.sort(new int[]{42}, "desc"))
        );
    }

    @Test
    @DisplayName("含负数与重复元素")
    void testNegativeAndDuplicates() {
        assertArrayEquals(new int[]{-3, 0, 2, 2, 7},
                sortService.sort(new int[]{2, -3, 7, 2, 0}, "asc"));
    }

    @Test
    @DisplayName("不修改入参数组")
    void testInputNotMutated() {
        int[] input = {5, 3, 8, 1};
        sortService.sort(input, "asc");
        assertArrayEquals(new int[]{5, 3, 8, 1}, input);
    }

    @Test
    @DisplayName("非法入参应抛 IllegalArgumentException")
    void testInvalidArguments() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> sortService.sort(null, "asc")),
                () -> assertThrows(IllegalArgumentException.class, () -> sortService.sort(new int[]{1}, "up")),
                () -> assertThrows(IllegalArgumentException.class, () -> sortService.sort(new int[]{1}, null))
        );
    }

    @Test
    @DisplayName("sumToN 计算 1 到 n 的和")
    void testSumToN() {
        assertAll(
                () -> assertEquals(0L, sortService.sumToN(0)),
                () -> assertEquals(1L, sortService.sumToN(1)),
                () -> assertEquals(55L, sortService.sumToN(10)),
                () -> assertEquals(5050L, sortService.sumToN(100)),
                () -> assertEquals(500500L, sortService.sumToN(1000))
        );
    }

    @Test
    @DisplayName("sumToN 负数入参抛 IllegalArgumentException")
    void testSumToNNegative() {
        assertThrows(IllegalArgumentException.class, () -> sortService.sumToN(-1));
    }

    @Test
    @DisplayName("rmbUpper 输出人民币大写")
    void testRmbUpper() {
        assertAll(
                () -> assertEquals("零元整", sortService.rmbUpper(0)),
                () -> assertEquals("壹万零捌拾陆元整", sortService.rmbUpper(10086)),
                () -> assertEquals("贰拾壹亿肆仟柒佰肆拾捌万叁仟陆佰肆拾柒元整",
                        sortService.rmbUpper(Integer.MAX_VALUE))
        );
    }

    @Test
    @DisplayName("rmbUpper 负数入参抛 IllegalArgumentException")
    void testRmbUpperNegative() {
        assertThrows(IllegalArgumentException.class, () -> sortService.rmbUpper(-1));
    }

    @Test
    @DisplayName("subtract 计算两个整数的差")
    void testSubtract() {
        assertAll(
                () -> assertEquals(7L, sortService.subtract(10, 3)),
                () -> assertEquals(-7L, sortService.subtract(3, 10)),
                () -> assertEquals(4294967295L,
                        sortService.subtract(Integer.MAX_VALUE, Integer.MIN_VALUE))
        );
    }
}
