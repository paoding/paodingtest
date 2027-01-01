package com.paoding.controller;

import com.paoding.application.ArithmeticUseCase;
import com.paoding.controller.dto.SubtractResponse;
import com.paoding.controller.dto.SumResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(produces = "application/json;charset=UTF-8")
public class ArithmeticController {
    private final ArithmeticUseCase arithmetic;
    public ArithmeticController(ArithmeticUseCase arithmetic) { this.arithmetic = arithmetic; }
    @GetMapping("/api/sum") public SumResponse sum(@RequestParam int n) { return new SumResponse(n, arithmetic.sumToN(n)); }
    @GetMapping("/api/subtract") public SubtractResponse subtract(@RequestParam int a, @RequestParam int b) { return new SubtractResponse(a,b,arithmetic.subtract(a,b)); }
}
