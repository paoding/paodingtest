package com.paoding.controller;

import com.paoding.application.ArithmeticService;
import com.paoding.application.MoneyTextService;
import com.paoding.application.SortingService;
import com.paoding.application.TextMetricsService;
import com.paoding.application.TranslationService;
import com.paoding.translation.TranslatorEngine;
import com.paoding.controller.ArithmeticController;
import com.paoding.controller.MoneyTextController;
import com.paoding.controller.TextMetricsController;
import com.paoding.controller.TranslationController;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest({SortController.class, ArithmeticController.class, MoneyTextController.class, TextMetricsController.class, TranslationController.class})
@Import({SortingService.class, ArithmeticService.class, MoneyTextService.class, TextMetricsService.class, TranslationService.class, TranslatorEngine.class})
@DisplayName("数组排序、求和、人民币大写、相减与翻译 HTTP API")
class SortControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("默认升序：GET /api/sort?numbers=5,3,8,1")
    void testSortDefaultAsc() throws Exception {
        mockMvc.perform(get("/api/sort").param("numbers", "5,3,8,1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.order").value("asc"))
                .andExpect(jsonPath("$.count").value(4))
                .andExpect(jsonPath("$.input[0]").value(5))
                .andExpect(jsonPath("$.sorted[0]").value(1))
                .andExpect(jsonPath("$.sorted[3]").value(8));
    }

    @Test
    @DisplayName("降序：order=desc，允许空格")
    void testSortDesc() throws Exception {
        mockMvc.perform(get("/api/sort")
                        .param("numbers", "5, 3, 8, 1")
                        .param("order", "desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.order").value("desc"))
                .andExpect(jsonPath("$.sorted[0]").value(8))
                .andExpect(jsonPath("$.sorted[3]").value(1));
    }

    @Test
    @DisplayName("统计字符串字符数")
    void testCharacterCount() throws Exception {
        mockMvc.perform(get("/api/character-count").param("text", "你好😀"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("你好😀"))
                .andExpect(jsonPath("$.count").value(3));
    }

    @Test
    @DisplayName("缺少 numbers 参数返回 400")
    void testMissingNumbers() throws Exception {
        mockMvc.perform(get("/api/sort"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("非法整数返回 400 并带错误信息")
    void testInvalidNumber() throws Exception {
        mockMvc.perform(get("/api/sort").param("numbers", "5,abc,8"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("numbers 含非法整数: \"abc\""));
    }

    @Test
    @DisplayName("非法 order 返回 400 并带错误信息")
    void testInvalidOrder() throws Exception {
        mockMvc.perform(get("/api/sort")
                        .param("numbers", "1,2")
                        .param("order", "up"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @DisplayName("1 到 n 求和：GET /api/sum?n=100")
    void testSumToN() throws Exception {
        mockMvc.perform(get("/api/sum").param("n", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.n").value(100))
                .andExpect(jsonPath("$.sum").value(5050));
    }

    @Test
    @DisplayName("n=0 返回 0")
    void testSumZero() throws Exception {
        mockMvc.perform(get("/api/sum").param("n", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.n").value(0))
                .andExpect(jsonPath("$.sum").value(0));
    }

    @Test
    @DisplayName("负数 n 返回 400 并带错误信息")
    void testSumNegative() throws Exception {
        mockMvc.perform(get("/api/sum").param("n", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @DisplayName("缺少 n 参数返回 400")
    void testSumMissingN() throws Exception {
        mockMvc.perform(get("/api/sum"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("人民币大写：GET /api/rmb-upper?amount=10086")
    void testRmbUpper() throws Exception {
        mockMvc.perform(get("/api/rmb-upper").param("amount", "10086"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amount").value(10086))
                .andExpect(jsonPath("$.upper").value("壹万零捌拾陆元整"));
    }

    @Test
    @DisplayName("人民币大写 amount=0 返回零元整")
    void testRmbUpperZero() throws Exception {
        mockMvc.perform(get("/api/rmb-upper").param("amount", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.upper").value("零元整"));
    }

    @Test
    @DisplayName("人民币大写 负数 amount 返回 400 并带错误信息")
    void testRmbUpperNegative() throws Exception {
        mockMvc.perform(get("/api/rmb-upper").param("amount", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @DisplayName("人民币大写缺少 amount 参数返回 400")
    void testRmbUpperMissingAmount() throws Exception {
        mockMvc.perform(get("/api/rmb-upper"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("两数相减：GET /api/subtract?a=10&b=3")
    void testSubtract() throws Exception {
        mockMvc.perform(get("/api/subtract")
                        .param("a", "10")
                        .param("b", "3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.a").value(10))
                .andExpect(jsonPath("$.b").value(3))
                .andExpect(jsonPath("$.difference").value(7));
    }

    @Test
    @DisplayName("相减结果为负数")
    void testSubtractNegativeDifference() throws Exception {
        mockMvc.perform(get("/api/subtract")
                        .param("a", "3")
                        .param("b", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.difference").value(-7));
    }

    @Test
    @DisplayName("缺少 a 参数返回 400")
    void testSubtractMissingA() throws Exception {
        mockMvc.perform(get("/api/subtract").param("b", "3"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("非整数参数返回 400")
    void testSubtractInvalidNumber() throws Exception {
        mockMvc.perform(get("/api/subtract")
                        .param("a", "10.5")
                        .param("b", "3"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("中译英：GET /api/translate?text=你好，世界！")
    void testTranslateChineseToEnglish() throws Exception {
        mockMvc.perform(get("/api/translate").param("text", "你好，世界！"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json;charset=UTF-8"))
                .andExpect(jsonPath("$.text").value("你好，世界！"))
                .andExpect(jsonPath("$.direction").value("zh-en"))
                .andExpect(jsonPath("$.translation").value("Hello, world!"));
    }

    @Test
    @DisplayName("英译中：自动识别英文输入")
    void testTranslateEnglishToChinese() throws Exception {
        mockMvc.perform(get("/api/translate").param("text", "How are you?"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.direction").value("en-zh"))
                .andExpect(jsonPath("$.translation").value("你好吗？"));
    }

    @Test
    @DisplayName("显式指定 direction 参数")
    void testTranslateExplicitDirection() throws Exception {
        mockMvc.perform(get("/api/translate")
                        .param("text", "你好")
                        .param("direction", "zh-en"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.direction").value("zh-en"))
                .andExpect(jsonPath("$.translation").value("Hello"));
    }

    @Test
    @DisplayName("翻译非法 direction 返回 400 并带错误信息")
    void testTranslateInvalidDirection() throws Exception {
        mockMvc.perform(get("/api/translate")
                        .param("text", "你好")
                        .param("direction", "fr-en"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType("application/json;charset=UTF-8"))
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @DisplayName("翻译空白文本返回 400")
    void testTranslateBlankText() throws Exception {
        mockMvc.perform(get("/api/translate").param("text", "   "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("text 不能为空"));
    }

    @Test
    @DisplayName("翻译缺少 text 参数返回 400")
    void testTranslateMissingText() throws Exception {
        mockMvc.perform(get("/api/translate"))
                .andExpect(status().isBadRequest());
    }
}
