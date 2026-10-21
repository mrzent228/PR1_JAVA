package org.example.calculator;

import org.example.calculator.InvalidInputException;
import org.example.calculator.Calculator;
class CalculatorTest {

    private Calculator calculator;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @org.junit.jupiter.api.Test
    void add() {
        org.junit.jupiter.api.Assertions.assertEquals(15.0, calculator.add(10.0, 5.0), 0.0001);
    }

    @org.junit.jupiter.api.Test
    void subtract() {
        org.junit.jupiter.api.Assertions.assertEquals(5.0, calculator.subtract(10.0, 5.0), 0.0001);
    }

    @org.junit.jupiter.api.Test
    void multiply() {
        org.junit.jupiter.api.Assertions.assertEquals(50.0, calculator.multiply(10.0, 5.0), 0.0001);
    }

    @org.junit.jupiter.api.Test
    void divide() {
        // Обычное деление
        org.junit.jupiter.api.Assertions.assertEquals(2.0, calculator.divide(10.0, 5.0), 0.0001);

        // Проверка деления на ноль (ArithmeticException)
        ArithmeticException exception = org.junit.jupiter.api.Assertions.assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10.0, 0.0)
        );
        org.junit.jupiter.api.Assertions.assertTrue(exception.getMessage().contains("ділення на нуль"));
    }

    @org.junit.jupiter.api.Test
    void sqrt() throws InvalidInputException {
        // Корректное значение
        org.junit.jupiter.api.Assertions.assertEquals(3.0, calculator.sqrt(9.0), 0.0001);

        // Проверка собственного исключения InvalidInputException при отрицательном числе
        InvalidInputException exception = org.junit.jupiter.api.Assertions.assertThrows(
                InvalidInputException.class,
                () -> calculator.sqrt(-9.0)
        );
        org.junit.jupiter.api.Assertions.assertTrue(exception.getMessage().contains("від'ємного числа"));
    }
}