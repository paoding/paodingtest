# paodingtest

测试仓库 —— 用于验证 Git / SSH 通路，同时放一个带 JUnit 5 测试的 Java 示例：**1 到 n 的求和**。

## 目录结构

```
paodingtest/
├── pom.xml
├── README.md
├── .gitignore
├── ssh-test.txt
└── src/
    ├── main/java/com/paoding/
    │   ├── Sum.java        # 求和逻辑：公式实现 + 循环实现
    │   └── App.java        # 命令行入口，打印求和过程
    └── test/java/com/paoding/
        └── SumTest.java    # JUnit 5 测试
```

## Sum 类

两个互相独立的实现，用于交叉验证：

| 方法 | 说明 |
|---|---|
| `Sum.byFormula(int n)` | 高斯公式 `n * (n + 1) / 2` |
| `Sum.byLoop(int n)` | 循环累加，作为独立参照 |
| `Sum.expression(int n)` | 展开成 `1 + 2 + ... + n`，超过 10 项省略中间 |

负数入参统一抛 `IllegalArgumentException`。

## 测试（JUnit 5）

`SumTest` 覆盖四类场景：

- `n = 100` 时公式实现与循环实现都等于 `5050`，且两者一致
- 参数化用例：`n = 0 / 1 / 10 / 100 / 1000`
- 负数入参应抛 `IllegalArgumentException`
- 展开式格式：短序列逐个列出，长序列省略中间

### 运行

```bash
# 跑全部测试
mvn test

# 编译并运行入口程序（默认 n=100）
mvn -q compile
java -cp target/classes com.paoding.App 100
```

### 实测结果

```
Test run finished after 146 ms
[         8 tests found           ]
[         8 tests successful      ]
[         0 tests failed          ]
```

```
========== 1 到 n 求和 ==========
n = 100
1 + 2 + 3 + ... + 100 = 5050
循环实现校验: 5050
```

## 环境要求

JDK 11 及以上（`pom.xml` 里 `maven.compiler.release=11`），Maven 3.6+。
