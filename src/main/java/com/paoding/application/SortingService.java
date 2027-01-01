package com.paoding.application;

import org.springframework.stereotype.Service;
import java.util.Arrays;

@Service
public class SortingService implements SortingUseCase {
    @Override
    public int[] sort(int[] numbers, String order) {
        if (numbers == null) throw new IllegalArgumentException("numbers 不能为空");
        if (!ORDER_ASC.equals(order) && !ORDER_DESC.equals(order)) {
            throw new IllegalArgumentException("order 只支持 asc / desc，当前传入 " + order);
        }
        int[] sorted = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sorted);
        if (ORDER_DESC.equals(order)) {
            for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
                int tmp = sorted[i]; sorted[i] = sorted[j]; sorted[j] = tmp;
            }
        }
        return sorted;
    }
}
