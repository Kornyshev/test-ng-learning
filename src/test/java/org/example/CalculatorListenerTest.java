package org.example;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)  // Подключаем наш кастомный Listener
public class CalculatorListenerTest extends BaseClass {

    private final Calculator calculator = new Calculator();

    @Test
    public void testAdditionPass() {
        int result = calculator.add(2, 3);
        Assert.assertEquals(result, 5);
    }

    @Test
    public void testDivisionFail() {
        int result = calculator.divide(10, 2);
        // специально делаем ошибку, ожидаем неправильный результат
        Assert.assertEquals(result, 10, "Тест специально провален для демонстрации Listener");
    }

    @Test
    public void testSkipped() {
        throw new SkipException("Пропускаем тест специально для демонстрации Listener");
    }
}

