package com.paoding.service;

import com.paoding.RmbUpper;
import com.paoding.Sum;
import com.paoding.Subtract;
import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * 数组排序、1 到 n 求和、人民币大写与相减的逻辑计算层。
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

    /**
     * 计算 1 到 n 的和：1 + 2 + ... + n。
     *
     * @param n 上限，必须 &gt;= 0
     * @return 1 到 n 的和（long，避免 int 溢出）
     * @throws IllegalArgumentException n 为负数时抛出
     */
    public long sumToN(int n) {
        return Sum.byFormula(n);
    }

    /**
     * 人民币金额大写转换：把整数金额转成财务大写文字。
     *
     * <pre>
     *   10086 -> 壹万零捌拾陆元整
     *   0     -> 零元整
     * </pre>
     *
     * @param amount 金额（单位：元），必须 &gt;= 0
     * @return 人民币大写文字
     * @throws IllegalArgumentException amount 为负数时抛出
     */
    public String rmbUpper(int amount) {
        return RmbUpper.of(amount);
    }

    /**
     * 计算两个整数的差：a - b。
     *
     * @param a 被减数
     * @param b 减数
     * @return 差值（long，避免 int 相减溢出）
     */
    public long subtract(int a, int b) {
        return Subtract.subtract(a, b);
    }
}
