package com.example.securitiesorder.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Контроллер домашней страницы (ЛР 2.2).
 * Обрабатывает GET-запрос к корневому пути "/" и возвращает логическое имя представления.
 */
@Controller
public class HomeController {

    /**
     * Обработчик запроса на главную страницу.
     * @return логическое имя шаблона "home" (без расширения .html)
     */
    @GetMapping("/")
    public String home() {
        return "home";
    }
}