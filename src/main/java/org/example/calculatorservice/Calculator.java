package org.example.calculatorservice;

import jakarta.jws.WebService;

@WebService
public interface Calculator {
    double sum(double a, double b);
    double subtraction(double a, double b);
    double multiplication(double a, double b);
    double division(double a, double b);
    double power(double base, double exponent);
    double squareRoot(double number);
    double naturalLog(double number);
}
