package com.paoding.controller;

import com.paoding.service.SortService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 数组排序、1 到 n 求和、人民币大写与相减查询接口。
 *
 * <pre>
 *   GET /api/sort?numbers=5,3,8,1&order=asc
 *   -> {"input":[5,3,8,1],"order":"asc","count":4,"sorted":[1,3,5,8]}
 *   GET /api/sum?n=100
 *   -> {"n":100,"sum":5050}
 *   GET /api/rmb-upper?amount=10086
 *   -> {"amount":10086,"upper":"壹万零捌拾陆元整"}
 *   GET /api/subtract?a=10&b=3
 *   -> {"a":10,"b":3,"difference":7}
 * </pre>
 */
@RestController
public class SortController {

    private final SortService sortService;

    public SortController(SortService sortService) {
        this.sortService = sortService;
    }

    /**
     * @param numbers 逗号分隔的整数，如 {@code 5,3,8,1}
     * @param order   排序方向，默认 asc
     */
    @GetMapping("/api/sort")
    public Map<String, Object> sort(@RequestParam String numbers,
                                    @RequestParam(defaultValue = SortService.ORDER_ASC) String order) {
        int[] input = parseNumbers(numbers);
        int[] sorted = sortService.sort(input, order);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("input", input);
        result.put("order", order);
        result.put("count", sorted.length);
        result.put("sorted", sorted);
        return result;
    }

    /**
     * 计算 1 到 n 的和，调用 {@link SortService#sumToN(int)}。
     *
     * @param n 求和上限，必须 &gt;= 0
     */
    @GetMapping("/api/sum")
    public Map<String, Object> sum(@RequestParam int n) {
        long sum = sortService.sumToN(n);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("n", n);
        result.put("sum", sum);
        return result;
    }

    /**
     * 人民币金额大写转换，调用 {@link SortService#rmbUpper(int)}。
     *
     * @param amount 金额（单位：元），必须 &gt;= 0
     */
    @GetMapping("/api/rmb-upper")
    public Map<String, Object> rmbUpper(@RequestParam int amount) {
        String upper = sortService.rmbUpper(amount);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("amount", amount);
        result.put("upper", upper);
        return result;
    }

    /**
     * 计算两个整数的差：a - b，调用 {@link SortService#subtract(int, int)}。
     *
     * @param a 被减数
     * @param b 减数
     */
    @GetMapping("/api/subtract")
    public Map<String, Object> subtract(@RequestParam int a, @RequestParam int b) {
        long difference = sortService.subtract(a, b);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("a", a);
        result.put("b", b);
        result.put("difference", difference);
        return result;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequest(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Collections.singletonMap("error", e.getMessage()));
    }

    private static int[] parseNumbers(String numbers) {
        String[] parts = numbers.split(",");
        int[] values = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i].trim();
            try {
                values[i] = Integer.parseInt(part);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("numbers 含非法整数: \"" + part + "\"");
            }
        }
        return values;
    }
}
