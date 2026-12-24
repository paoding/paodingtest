package com.paoding;

/**
 * 命令行入口：打印 1 到 n 的求和过程。
 *
 * <pre>
 *   mvn -q compile exec:java -Dexec.mainClass=com.paoding.App
 *   # 或不用插件，直接跑 class
 *   java -cp target/classes com.paoding.App
 * </pre>
 */
public final class App {

    private App() {
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 100;
        long start = System.currentTimeMillis();

        System.out.println("========== 1 到 n 求和 ==========");
        System.out.println("n = " + n);
        System.out.println(Sum.expression(n) + " = " + Sum.byFormula(n));
        System.out.println("循环实现校验: " + Sum.byLoop(n));
        System.out.println("总耗时: " + (System.currentTimeMillis() - start) + " ms");
    }
}
