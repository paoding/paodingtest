# paodingtest

测试仓库 —— 用于验证 Git 与 SSH 通路，同时放一个可运行的 Java 示例。

## 目录结构

```
.
├── README.md
├── .gitignore
├── ssh-test.txt
└── src/main/java/com/paoding/SumTest.java
```

## SumTest：1 到 n 的求和

一个不依赖 JUnit 的 Java 测试类，用两种互相独立的实现交叉验证结果：

- `sumByFormula(int n)` —— 高斯公式 `n * (n + 1) / 2`
- `sumByLoop(int n)` —— 循环累加
- `testSumWhenNIs100()` —— 测试方法，验证 `n = 100` 时两种实现都等于 `5050`

### 编译与运行

需要 JDK 11 及以上：

```bash
javac -encoding UTF-8 -d out src/main/java/com/paoding/SumTest.java
java -cp out com.paoding.SumTest
```

### 运行结果（n = 100）

```
========== 1 到 n 求和 · 测试开始 ==========
测试方法: testSumWhenNIs100()

[1] 公式实现  1 + 2 + 3 + ... + 100 = 5050
[2] 循环实现  1 + 2 + 3 + ... + 100 = 5050
[3] 期望值    5050

  公式结果 == 期望值            PASS  (实际 5050 / 期望 5050)
  循环结果 == 期望值            PASS  (实际 5050 / 期望 5050)
  两种实现结果一致               PASS  (实际 5050 / 期望 5050)

>>> 测试结果: PASS（n=100 的求和为 5050）
========== 测试结束 ==========
```

边界用例还覆盖了 `n = 0 / 1 / 10` 以及负数入参（应抛 `IllegalArgumentException`）。
