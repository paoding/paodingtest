package com.paoding.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * 数组排序的逻辑计算层：接收整型数组与排序方向，返回排好序的新数组。
 */
@Service
public class SortService {

    public static final String ORDER_ASC = "asc";
    public static final String ORDER_DESC = "desc";

    /**
     * 对数组排序，不修改入参数组。
     *
     * @param numbers 待排序数组，不能为 null
     * @param order   排序方向：{@code asc} 升序 / {@code desc} 降序
     * @return 排序后的新数组
     * @throws IllegalArgumentException numbers 为 null 或 order 非法时抛出
     */
    public int[] sort(int[] numbers, String order) {
        if (numbers == null) {
            throw new IllegalArgumentException("numbers 不能为空");
        }
        if (!ORDER_ASC.equals(order) && !ORDER_DESC.equals(order)) {
            throw new IllegalArgumentException("order 只支持 asc / desc，当前传入 " + order);
        }

        int[] sorted = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sorted);
        if (ORDER_DESC.equals(order)) {
            for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
                int tmp = sorted[i];
                sorted[i] = sorted[j];
                sorted[j] = tmp;
            }
        }
        return sorted;
    }
}