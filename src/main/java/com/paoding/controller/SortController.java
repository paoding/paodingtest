package com.paoding.controller;

import com.paoding.service.SortService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 数组排序查询接口。
 *
 * <pre>
 *   GET /api/sort?numbers=5,3,8,1&order=asc
 *   -> {"input":[5,3,8,1],"order":"asc","count":4,"sorted":[1,3,5,8]}
 * </pre>
 */
@RestController
@RequestMapping("/api/sort")
public class SortController {

    private final SortService sortService;

    public SortController(SortService sortService) {
        this.sortService = sortService;
    }

    /**
     * @param numbers 逗号分隔的整数，如 {@code 5,3,8,1}
     * @param order   排序方向，默认 asc
     */
    @GetMapping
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