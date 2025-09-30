package org.example;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Пример кастомного Listener в TestNG.
 * Реализуем интерфейс ITestListener и переопределяем методы.
 */
public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("[LISTENER] Начало выполнения тестового набора: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("[LISTENER] Завершение выполнения тестового набора: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[LISTENER] Старт теста: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[LISTENER] Тест УСПЕШНО выполнен: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("[LISTENER] Тест ПРОВАЛЕН: " + result.getMethod().getMethodName());
        System.out.println("Причина: " + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[LISTENER] Тест ПРОПУЩЕН: " + result.getMethod().getMethodName());
    }
}

