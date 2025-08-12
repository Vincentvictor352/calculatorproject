package com.victor.CalculatorProject.service;

import com.victor.CalculatorProject.model.Calculator;
import com.victor.CalculatorProject.model.Constants;
import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImpl implements CalculatorService{
    @Override
    public Calculator addition(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstValue());
        int sv = Integer.parseInt(calculator.getSecondValue());
        int res = fv + sv;

        return new Calculator(calculator.getFirstValue(), calculator.getSecondValue(), String.valueOf(res), Constants.ADD);

    }
    @Override
    public Calculator substraction(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstValue());
        int sv = Integer.parseInt(calculator.getSecondValue());
        int res = fv > sv ? fv - sv : sv  - fv;

        return new Calculator(calculator.getFirstValue(), calculator.getSecondValue(), String.valueOf(res), Constants.SUB);

    }

    @Override
    public Calculator multiplication(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstValue());
        int sv = Integer.parseInt(calculator.getSecondValue());
        int res = fv * sv ;

        return new Calculator(calculator.getFirstValue(), calculator.getSecondValue(), String.valueOf(res), Constants.MUL);

    }

    @Override
    public Calculator division(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstValue());
        int sv = Integer.parseInt(calculator.getSecondValue());
        int res = fv > sv ? fv / sv : sv  / fv;

        return new Calculator(calculator.getFirstValue(), calculator.getSecondValue(), String.valueOf(res), Constants.DIV);

    }

    @Override
    public Calculator modulo(Calculator calculator) {
        int fv = Integer.parseInt(calculator.getFirstValue());
        int sv = Integer.parseInt(calculator.getSecondValue());
        int res = fv % sv ;

        return new Calculator(calculator.getFirstValue(), calculator.getSecondValue(), String.valueOf(res), Constants.MOD);

    }
}