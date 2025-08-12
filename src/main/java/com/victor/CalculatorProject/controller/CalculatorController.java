package com.victor.CalculatorProject.controller;

import com.victor.CalculatorProject.model.Calculator;
import com.victor.CalculatorProject.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello/api")
public class CalculatorController {

    private final CalculatorService calculatorService;

    @Autowired
    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @PostMapping("/addition")
    public ResponseEntity<Calculator> addition(@RequestBody Calculator calculator) {
        return ResponseEntity.ok(calculatorService.addition(calculator));
    }

    @PostMapping("/subtraction")
    public ResponseEntity<Calculator> subtraction(@RequestBody Calculator calculator) {
        return ResponseEntity.ok(calculatorService.substraction(calculator));
    }

    @PostMapping("/multiplication")
    public ResponseEntity<Calculator> multiplication(@RequestBody Calculator calculator) {
        return ResponseEntity.ok(calculatorService.multiplication(calculator));
    }

    @PostMapping("/division")
    public ResponseEntity<Calculator> division(@RequestBody Calculator calculator) {
        return ResponseEntity.ok(calculatorService.division(calculator));
    }

    @PostMapping("/modulo")
    public ResponseEntity<Calculator> modulo(@RequestBody Calculator calculator) {
        return ResponseEntity.ok(calculatorService.modulo(calculator));
    }
}
