package com.paoding.controller;

import com.paoding.application.SortingUseCase;
import com.paoding.controller.dto.SortResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(produces = "application/json;charset=UTF-8")
public class SortController {
    private final SortingUseCase sorting;
    public SortController(SortingUseCase sorting) { this.sorting = sorting; }

    @GetMapping("/api/sort")
    public SortResponse sort(@RequestParam String numbers,
                             @RequestParam(defaultValue = SortingUseCase.ORDER_ASC) String order) {
        int[] input = parseNumbers(numbers);
        return new SortResponse(input, order, sorting.sort(input, order));
    }

    private static int[] parseNumbers(String numbers) {
        String[] parts = numbers.split(",");
        int[] values = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i].trim();
            try { values[i] = Integer.parseInt(part); }
            catch (NumberFormatException e) { throw new IllegalArgumentException("numbers 含非法整数: \"" + part + "\""); }
        }
        return values;
    }
}
