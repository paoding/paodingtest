package com.paoding;

/**
 * 1 到 n 的求和，提供两种互相独立的实现，便于交叉验证。
 */
public final class Sum {

    private Sum() {
    }

    /**
     * 高斯公式：1 + 2 + ... + n = n * (n + 1) / 2。
     *
     * @param n 上限，必须 &gt;= 0
     * @return 1 到 n 的和
     * @throws IllegalArgumentException n 为负数时抛出
     */
    public static long byFormula(int n) {
        requireNonNegative(n);
        return (long) n * (n + 1) / 2;
    }

    /**
     * 循环累加，作为公式实现的独立参照。
     *
     * @param n 上限，必须 &gt;= 0
     * @return 1 到 n 的和
     * @throws IllegalArgumentException n 为负数时抛出
     */
    public static long byLoop(int n) {
        requireNonNegative(n);
        long sum = 0L;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    /**
     * 把 1..n 展开成 {@code "1 + 2 + ... + n"}，超过 10 项时省略中间部分。
     */
    public static String expression(int n) {
        if (n <= 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        if (n <= 10) {
            for (int i = 1; i <= n; i++) {
                sb.append(i);
                if (i < n) {
                    sb.append(" + ");
                }
            }
        } else {
            sb.append("1 + 2 + 3 + ... + ").append(n);
        }
        return sb.toString();
    }

    private static void requireNonNegative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n 必须 >= 0，当前传入 " + n);
        }
    }
}
