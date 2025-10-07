package com.example.calculator.controller;

import com.example.calculator.dto.CalculateRequest;
import com.example.calculator.dto.CalculateResponse;
import com.example.calculator.service.CalculatorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Validated
public class CalculatorController {
    private final CalculatorService service;

    public CalculatorController(CalculatorService service) {
        this.service = service;
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculate(@Valid @RequestBody CalculateRequest req) {
        try {
            double result = service.calculate(req.getOperation(), req.getOperand1(), req.getOperand2());
            return ResponseEntity.ok(new CalculateResponse(result));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}
