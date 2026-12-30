package com.paoding.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("数组排序 Service")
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
}