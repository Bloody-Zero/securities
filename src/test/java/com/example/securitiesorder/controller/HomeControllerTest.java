package com.example.securitiesorder.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Модульный тест для HomeController (ЛР 2.2).
 * Проверяет обработку запроса к домашней странице.
 */
@WebMvcTest(HomeController.class)
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testHomePage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())                                    // HTTP 200
                .andExpect(view().name("home"))                                // имя представления
                .andExpect(content().string(
                        org.hamcrest.Matchers.containsString(
                                "Добро пожаловать в систему управления поручениями"))); // текст на странице
    }
}