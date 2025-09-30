package org.example;

/**
 * Простой калькулятор для демонстрации работы TestNG
 */
public class Calculator {

    public int add(int a, int b) {
        return a + b; // сложение
    }

    public int subtract(int a, int b) {
        return a - b; // вычитание
    }

    public int multiply(int a, int b) {
        return a * b; // умножение
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divider cannot be zero!");
        }
        return a / b; // целочисленное деление
    }
}
