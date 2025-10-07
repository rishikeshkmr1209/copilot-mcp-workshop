package com.example.calculator.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    public double calculate(String operation, double a, double b) {
        if (operation == null) throw new IllegalArgumentException("operation must be provided");
        switch (operation.toLowerCase()) {
            case "add", "plus" -> {
                return a + b;
            }
            case "subtract", "sub", "minus" -> {
                return a - b;
            }
            case "multiply", "mul", "times" -> {
                return a * b;
            }
            case "divide", "div" -> {
                if (b == 0) throw new IllegalArgumentException("Division by zero is not allowed");
                return a / b;
            }
            default -> throw new IllegalArgumentException("Invalid operation: " + operation);
        }
    }
}
