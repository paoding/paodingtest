# paodingtest

测试仓库 —— 用于验证 Git / SSH 通路，包含以下示例：

- **1 到 n 的求和**：纯 Java 实现 + JUnit 5 测试，以及 `GET /api/sum` HTTP API
- **两个整数相减**：纯 Java 实现 + JUnit 5 测试，以及 `GET /api/subtract` HTTP API
- **数组排序 HTTP API**：Spring Boot 实现，Controller → Service 分层
- **人民币金额大写**：整数金额转财务大写文字，`GET /api/rmb-upper` HTTP API
- **中英文互译**：Service 翻译函数 + `GET /api/translate` HTTP API，内置词句库离线可用

## 目录结构

```
paodingtest/
├── pom.xml
├── README.md
├── .gitignore
├── ssh-test.txt
└── src/
    ├── main/java/com/paoding/
    │   ├── Sum.java                        # 求和逻辑：公式实现 + 循环实现
    │   ├── RmbUpper.java                   # 整数金额转人民币财务大写
    │   ├── Subtract.java                   # 两个整数相减，返回 long 避免溢出
    │   ├── Translator.java                 # 内置词句库中英文互译
    │   ├── App.java                        # 命令行入口，打印求和过程
    │   ├── Application.java                # Spring Boot 启动类（Web 服务入口）
    │   ├── controller/                    # 按领域拆分的 HTTP adapter 与 DTO
    │   ├── application/                   # focused use case interface 与实现
    │   ├── translation/                   # 翻译 engine seam
    │   └── service/SortService.java       # 兼容旧调用方的 deprecated facade
    └── test/java/com/paoding/
        ├── SumTest.java                            # JUnit 5 测试
        ├── RmbUpperTest.java                       # 人民币大写测试
        ├── SubtractTest.java                       # 相减单元测试
        ├── controller/SortControllerTest.java      # MockMvc 接口测试
        └── service/SortServiceTest.java            # Service 单元测试
```

## 数组排序 HTTP API

`GET /api/sort`，Controller 接收参数后调用排序 use case 完成排序计算。

| 参数 | 必填 | 说明 |
|---|---|---|
| `numbers` | 是 | 逗号分隔的整数，如 `5,3,8,1`（允许空格） |
| `order` | 否 | `asc` 升序（默认）/ `desc` 降序 |

### 启动与调用

```bash
# 启动 Web 服务（默认端口 8080）
mvn spring-boot:run

# 升序
curl 'http://localhost:8080/api/sort?numbers=5,3,8,1'
# -> {"input":[5,3,8,1],"order":"asc","count":4,"sorted":[1,3,5,8]}

# 降序
curl 'http://localhost:8080/api/sort?numbers=5,3,8,1&order=desc'
# -> {"input":[5,3,8,1],"order":"desc","count":4,"sorted":[8,5,3,1]}
```

参数缺失、含非法整数或 `order` 非法时返回 `400`，如 `{"error":"numbers 含非法整数: \"abc\""}`。

## 1 到 n 求和 HTTP API

`GET /api/sum`，Controller 接收 `n` 后调用 arithmetic use case 完成求和（底层复用 `Sum.byFormula`）。

| 参数 | 必填 | 说明 |
|---|---|---|
| `n` | 是 | 求和上限，整数且 `>= 0` |

```bash
curl 'http://localhost:8080/api/sum?n=100'
# -> {"n":100,"sum":5050}
```

负数 `n` 或参数缺失、非整数时返回 `400`，如 `{"error":"n 必须 >= 0，当前传入 -1"}`。

## 人民币金额大写 HTTP API

`GET /api/rmb-upper`，Controller 接收 `amount` 后调用 money text use case，
底层是 `RmbUpper.of(int amount)`。

| 参数 | 必填 | 说明 |
|---|---|---|
| `amount` | 是 | 整数金额（单位：元），`>= 0`，最大 `2147483647` |

```bash
curl 'http://localhost:8080/api/rmb-upper?amount=10086'
# -> {"amount":10086,"upper":"壹万零捌拾陆元整"}

curl 'http://localhost:8080/api/rmb-upper?amount=0'
# -> {"amount":0,"upper":"零元整"}
```

按财务大写惯例输出：数字用 `零壹贰叁肆伍陆柒捌玖`，位权用 `拾佰仟万亿`，连续的 `0` 只读一个“零”，
每级（万、亿）末尾的 `0` 不读，整数金额统一以“元整”结尾，如 `123456789` 输出
`壹亿贰仟叁佰肆拾伍万陆仟柒佰捌拾玖元整`。

负数 `amount`、参数缺失或非整数时返回 `400`，如 `{"error":"金额必须 >= 0，当前传入 -1"}`。

## 两个整数相减 HTTP API

`GET /api/subtract`，计算 `a - b`，返回值使用 `long`，避免两个 `int` 相减时溢出。

| 参数 | 必填 | 说明 |
|---|---|---|
| `a` | 是 | 被减数，整数 |
| `b` | 是 | 减数，整数 |

```bash
curl 'http://localhost:8080/api/subtract?a=10&b=3'
# -> {"a":10,"b":3,"difference":7}
```

参数缺失或不是整数时返回 `400`。

## 中英文互译 HTTP API

`GET /api/translate`，Controller 接收文本和可选方向，调用 translation use case 完成翻译。
实现使用内置双语词句库：优先匹配完整常用句，未命中时再按常用词组合，全程离线、不依赖外部密钥。

| 参数 | 必填 | 说明 |
|---|---|---|
| `text` | 是 | 待翻译的中文或英文文本 |
| `direction` | 否 | `auto` 自动识别（默认）/ `zh-en` 中译英 / `en-zh` 英译中 |

中文输入使用 GET 请求时，建议用 curl 的 `--data-urlencode` 或在浏览器中对文本做 URL 编码：

```bash
# 自动识别中文并翻译成英文
curl --get 'http://localhost:8080/api/translate' \
  --data-urlencode 'text=你好，世界！'
# -> {"text":"你好，世界！","direction":"zh-en","translation":"Hello, world!"}

# 自动识别英文并翻译成中文
curl --get 'http://localhost:8080/api/translate' \
  --data-urlencode 'text=How are you?'
# -> {"text":"How are you?","direction":"en-zh","translation":"你好吗？"}

# 显式指定方向
curl --get 'http://localhost:8080/api/translate' \
  --data-urlencode 'text=今天天气怎么样？' \
  --data-urlencode 'direction=zh-en'
# -> {"text":"今天天气怎么样？","direction":"zh-en","translation":"How is the weather today?"}
```

兼容 facade `SortService` 仍提供可直接调用的翻译函数：

| 方法 | 说明 |
|---|---|
| `translate(String text)` | 自动识别方向并翻译 |
| `translate(String text, String direction)` | 按 `auto` / `zh-en` / `en-zh` 翻译 |
| `translateZhToEn(String text)` | 中译英 |
| `translateEnToZh(String text)` | 英译中 |
| `resolveTranslationDirection(String text, String direction)` | 校验参数并返回实际翻译方向 |

`direction` 只支持 `auto`、`zh-en`、`en-zh`；文本为空或方向非法时返回 `400`。
内置词句库已覆盖常见问候、办公、天气、编程和接口场景；未收录的词语会保留原文，数字与专有名词不会丢失。

## Sum 类

两个互相独立的实现，用于交叉验证：

| 方法 | 说明 |
|---|---|
| `Sum.byFormula(int n)` | 高斯公式 `n * (n + 1) / 2` |
| `Sum.byLoop(int n)` | 循环累加，作为独立参照 |
| `Sum.expression(int n)` | 展开成 `1 + 2 + ... + n`，超过 10 项省略中间 |

负数入参统一抛 `IllegalArgumentException`。

## 测试（JUnit 5）

测试覆盖核心计算、Service 与 HTTP API：

- `n = 100` 时公式实现与循环实现都等于 `5050`，且两者一致
- 参数化用例：`n = 0 / 1 / 10 / 100 / 1000`
- 负数入参应抛 `IllegalArgumentException`
- 展开式格式：短序列逐个列出，长序列省略中间
- 相减常用值、负数结果与 `int` 边界，验证结果使用 `long` 避免溢出
- 人民币大写覆盖零、常用值、最大整数和非法负数
- 中英互译覆盖自动方向识别、显式方向、双向常用句、词级组合、空文本和非法方向
- 排序、求和、人民币大写、相减、翻译的 Service 行为，以及接口成功和错误场景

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
Tests run: 78, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

```
========== 1 到 n 求和 ==========
n = 100
1 + 2 + 3 + ... + 100 = 5050
循环实现校验: 5050
```

## 环境要求

JDK 11 及以上（`pom.xml` 里 `java.version=11`），Maven 3.6+，Web 框架为 Spring Boot 2.7.18。

## 重构后的架构

HTTP 入口已按领域拆分为 `SortController`、`ArithmeticController`、`MoneyTextController`、`TranslationController` 和 `TextMetricsController`。它们依赖 `com.paoding.application` 下的 focused use case interface，不再依赖聚合的 `SortService`。

响应使用 `controller/dto` 下的类型化 DTO，统一错误响应由 `ApiExceptionHandler` 处理。`SortService` 保留为 deprecated compatibility facade，便于旧调用方渐进迁移。翻译入口通过 `TranslationEngine` adapter 隔离当前离线 `Translator`，后续可以替换词库或翻译引擎。
