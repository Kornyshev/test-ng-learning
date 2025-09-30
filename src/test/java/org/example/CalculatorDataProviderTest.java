package org.example;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Пример тестов с использованием DataProvider для калькулятора
 */
public class CalculatorDataProviderTest extends BaseClass {

    private final Calculator calculator = new Calculator();

    // --------------------------
    // DataProvider для сложения
    // --------------------------
    @DataProvider(name = "additionData")
    public Object[][] additionDataProvider() {
        return new Object[][]{
                {2, 3, 5},   // 2 + 3 = 5
                {-1, 5, 4},  // -1 + 5 = 4
                {0, 0, 0},   // 0 + 0 = 0
                {10, -3, 7}  // 10 + (-3) = 7
        };
    }

    @Test(dataProvider = "additionData", groups = {"addition"})
    public void testAdditionWithDataProvider(int a, int b, String expected) {
        int result = calculator.add(a, b);
        Assert.assertEquals(result, expected,
                "Сложение работает неправильно для входных данных: " + a + " + " + b);
    }

    // -----------------------------
    // DataProvider для деления
    // -----------------------------
    @DataProvider(name = "divisionData")
    public Object[][] divisionDataProvider() {
        return new Object[][]{
                {10, 2, 5},  // 10 / 2 = 5
                {9, 3, 3},   // 9 / 3 = 3
                {7, 1, 7}    // 7 / 1 = 7
        };
    }

    @Test(dataProvider = "divisionData", groups = {"division"})
    public void testDivisionWithDataProvider(int a, int b, int expected) {
        int result = calculator.divide(a, b);
        Assert.assertEquals(result, expected,
                "Деление работает неправильно для входных данных: " + a + " / " + b);
    }

    // --------------------------------------
    // DataProvider для проверки деления на 0
    // --------------------------------------
    @DataProvider(name = "divisionByZeroData")
    public Object[][] divisionByZeroDataProvider() {
        return new Object[][]{
                {10, 0},
                {5, 0}
        };
    }

    @Test(dataProvider = "divisionByZeroData",
            expectedExceptions = IllegalArgumentException.class,
            groups = {"division"})
    public void testDivisionByZeroWithDataProvider(int a, int b) {
        calculator.divide(a, b);
    }
}

