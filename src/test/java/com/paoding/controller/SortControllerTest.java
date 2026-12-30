package com.paoding.controller;

import com.paoding.service.SortService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SortController.class)
@Import(SortService.class)
@DisplayName("数组排序与求和 HTTP API")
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
}