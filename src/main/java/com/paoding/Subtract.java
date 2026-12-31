package com.paoding;

/**
 * 两个整数的减法计算。
 */
public final class Subtract {

    private Subtract() {
    }

    /**
     * 计算 a - b。
     *
     * @param a 被减数
     * @param b 减数
     * @return 差值；使用 long，避免 int 相减溢出
     */
    public static long subtract(int a, int b) {
        return (long) a - b;
    }
}
