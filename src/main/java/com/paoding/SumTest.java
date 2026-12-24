package com.paoding;

/**
 * 1 到 n 求和的测试类。
 *
 * <p>不依赖 JUnit，可直接用 JDK 运行：
 * <pre>
 *   javac -encoding UTF-8 -d out src/main/java/com/paoding/SumTest.java
 *   java -cp out com.paoding.SumTest
 * </pre>
 *
 * <p>测试思路：用两种互相独立的实现（高斯公式 / 循环累加）算同一个 n，
 * 再把结果与写死的期望值比对，三者一致才算通过。
 */
public class SumTest {

    /** 高斯公式：1 + 2 + ... + n = n * (n + 1) / 2 */
    public static long sumByFormula(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n 必须 >= 0，当前传入 " + n);
        }
        return (long) n * (n + 1) / 2;
    }

    /** 循环累加，作为独立参照实现 */
    public static long sumByLoop(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n 必须 >= 0，当前传入 " + n);
        }
        long sum = 0L;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    /** 把 1..n 展开成 "1 + 2 + ... + n"，过长时省略中间部分 */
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

    /** 核心测试：n = 100 */
    public static void testSumWhenNIs100() {
        final int n = 100;
        final long expected = 5050L;

        System.out.println("========== 1 到 n 求和 · 测试开始 ==========");
        System.out.println("测试方法: testSumWhenNIs100()");
        System.out.println();

        long byFormula = sumByFormula(n);
        long byLoop = sumByLoop(n);

        System.out.println("[1] 公式实现  " + expression(n) + " = " + byFormula);
        System.out.println("[2] 循环实现  " + expression(n) + " = " + byLoop);
        System.out.println("[3] 期望值    " + expected);
        System.out.println();

        boolean pass = true;
        pass &= check("公式结果 == 期望值", byFormula == expected, byFormula, expected);
        pass &= check("循环结果 == 期望值", byLoop == expected, byLoop, expected);
        pass &= check("两种实现结果一致", byFormula == byLoop, byFormula, byLoop);

        System.out.println();
        System.out.println(pass ? ">>> 测试结果: PASS（n=100 的求和为 5050）"
                                : ">>> 测试结果: FAIL");
        System.out.println("========== 测试结束 ==========");

        if (!pass) {
            System.exit(1);
        }
    }

    /** 边界用例：0、1、10、负数 */
    public static void testEdgeCases() {
        System.out.println();
        System.out.println("---------- 边界用例 ----------");
        int[] cases = {0, 1, 10};
        for (int n : cases) {
            long v = sumByLoop(n);
            System.out.printf("n = %-3d -> %-20s = %d%n", n, expression(n), v);
        }
        try {
            sumByLoop(-1);
            System.out.println("n = -1  -> 期望抛异常，但没有抛：FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("n = -1  -> 正确抛出异常: " + e.getMessage());
        }
    }

    private static boolean check(String label, boolean ok, long actual, long expectedValue) {
        System.out.printf("  %-22s %s  (实际 %d / 期望 %d)%n",
                label, ok ? "PASS" : "FAIL", actual, expectedValue);
        return ok;
    }

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        testSumWhenNIs100();
        testEdgeCases();
        System.out.println();
        System.out.println("总耗时: " + (System.currentTimeMillis() - start) + " ms");
    }
}
