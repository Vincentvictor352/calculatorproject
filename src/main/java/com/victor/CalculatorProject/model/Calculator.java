package com.victor.CalculatorProject.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Calculator {

    private String firstValue;   // First number as string
    private String secondValue;  // Fixed capitalization (was "SecondValue")
    private String result;       // Result of the calculation
    private String operation;    // Operation performed (e.g., addition, subtraction)
}
