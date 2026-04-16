package com.example.securitiesorder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главный класс приложения — информационная подсистема поручений
 * по сделкам с ценными бумагами (лабораторная работа 2.1).
 *
 * Аннотация @SpringBootApplication объединяет три ключевые аннотации:
 *   @Configuration — класс является источником конфигурации Spring;
 *   @EnableAutoConfiguration — Spring Boot автоматически настраивает компоненты
 *     на основе зависимостей в classpath;
 *   @ComponentScan — включает сканирование компонентов в текущем пакете и вложенных.
 */
@SpringBootApplication
public class SecuritiesOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecuritiesOrderApplication.class, args);
	}

}
