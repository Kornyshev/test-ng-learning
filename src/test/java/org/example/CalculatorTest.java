package org.example;

import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Тестовый класс для проверки методов калькулятора
 */
public class CalculatorTest extends BaseClass {

    private Calculator calculator;

    @BeforeClass
    public void setUpClass() {
        System.out.println(">>> [BeforeClass] Инициализация ресурсов для класса CalculatorTest");
    }

    @AfterClass
    public void tearDownClass() {
        System.out.println(">>> [AfterClass] Освобождение ресурсов для класса CalculatorTest");
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        System.out.println(">>> [BeforeMethod] Создаём новый экземпляр Calculator");
        calculator = new Calculator();
    }

    @AfterMethod
    public void tearDown() {
        System.out.println(">>> [AfterMethod] Очистка после теста");
    }

    @Test(priority = 1, description = "Проверка сложения", groups = {"addition"})
    public void testAddition() {
        int result = calculator.add(2, 3);
        Assert.assertEquals(result, 5, "Сложение работает неправильно");
    }

    @Test(priority = 2, description = "Проверка вычитания", groups = {"subtraction"})
    public void testSubtraction() {
        int result = calculator.subtract(5, 2);
        Assert.assertEquals(result, 3, "Вычитание работает неправильно");
    }

    @Test(priority = 3, description = "Проверка умножения", groups = {"multiplication"})
    public void testMultiplication() {
        int result = calculator.multiply(4, 3);
        Assert.assertEquals(result, 12, "Умножение работает неправильно");
    }

    @Test(priority = 4, description = "Проверка деления", groups = {"division"})
    public void testDivision() {
        int result = calculator.divide(10, 2);
        Assert.assertEquals(result, 5, "Деление работает неправильно");
    }

    @Test(priority = 5, expectedExceptions = IllegalArgumentException.class,
            description = "Проверка деления на ноль", groups = {"division"})
    public void testDivisionByZero() {
        calculator.divide(10, 0);
    }
}