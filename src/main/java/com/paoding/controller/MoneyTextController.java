package com.paoding.controller;

import com.paoding.application.MoneyTextUseCase;
import com.paoding.controller.dto.RmbUpperResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(produces = "application/json;charset=UTF-8")
public class MoneyTextController {
    private final MoneyTextUseCase money;
    public MoneyTextController(MoneyTextUseCase money) { this.money = money; }
    @GetMapping("/api/rmb-upper") public RmbUpperResponse rmbUpper(@RequestParam int amount) { return new RmbUpperResponse(amount, money.toUpper(amount)); }
}
