package com.example.calculator.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculatorServiceTest {
    private CalculatorService service;

    @BeforeEach
    void setUp() {
        service = new CalculatorService();
    }

    @Test
    void add_shouldReturnSum() {
        Assertions.assertEquals(5.0, service.calculate("add", 2.0, 3.0));
    }

    @Test
    void subtract_shouldReturnDifference() {
        Assertions.assertEquals(-1.0, service.calculate("subtract", 2.0, 3.0));
    }

    @Test
    void multiply_shouldReturnProduct() {
        Assertions.assertEquals(6.0, service.calculate("multiply", 2.0, 3.0));
    }

    @Test
    void divide_shouldReturnQuotient() {
        Assertions.assertEquals(2.0, service.calculate("divide", 6.0, 3.0));
    }

    @Test
    void divide_byZero_shouldThrow() {
        IllegalArgumentException ex = Assertions.assertThrows(IllegalArgumentException.class, () ->
                service.calculate("divide", 1.0, 0.0));
        Assertions.assertTrue(ex.getMessage().contains("Division by zero"));
    }

    @Test
    void invalidOperation_shouldThrow() {
        IllegalArgumentException ex = Assertions.assertThrows(IllegalArgumentException.class, () ->
                service.calculate("foo", 1.0, 2.0));
        Assertions.assertTrue(ex.getMessage().contains("Invalid operation"));
    }
}
