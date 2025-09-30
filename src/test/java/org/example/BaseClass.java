package org.example;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

/**
 * Базовый класс для всех тестов
 * Здесь можно хранить глобальные настройки и действия,
 * выполняемые один раз перед всеми тестами и после всех тестов
 */
public class BaseClass {

    @BeforeSuite
    void beforeSuite() {
        System.out.println(">>> [BeforeSuite] Запуск тестового набора: инициализация глобальных ресурсов");
    }

    @AfterSuite
    void afterSuite() {
        System.out.println(">>> [AfterSuite] Завершение тестового набора: освобождение глобальных ресурсов");
    }
}
