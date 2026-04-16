package com.example.securitiesorder;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Тестовый класс для проверки загрузки Spring-контекста (ЛР 2.1).
 *
 * Аннотация @SpringBootTest создаёт полный Application-контекст,
 * идентичный тому, что запускается в методе main().
 * Пустой метод contextLoads() удостоверяется, что контекст
 * инициализируется без ошибок — это базовый тест работоспособности каркаса.
 */
@SpringBootTest
class SecuritiesOrderApplicationTests {

	@Test
	void contextLoads() {
		// Тест проверяет, что Spring-контекст успешно загружается.
		// Если бы возникла ошибка конфигурации, тест завершился бы с исключением.
	}

}
