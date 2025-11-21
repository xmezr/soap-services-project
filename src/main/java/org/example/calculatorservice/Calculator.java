package org.example.calculatorservice;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService
public interface Calculator {
    @WebMethod(operationName = "sum")
    @WebResult(name = "sum")
    double sum(
            @WebParam(name = "addend1") double a,
            @WebParam(name = "addend2") double b);

    @WebMethod(operationName = "subtraction")
    @WebResult(name = "difference")
    double subtraction(
            @WebParam(name = "minuend") double a,
            @WebParam(name = "subtrahend") double b);

    @WebMethod(operationName = "multiplication")
    @WebResult(name = "product")
    double multiplication(
            @WebParam(name = "factor1") double a,
            @WebParam(name = "factor2") double b);

    @WebMethod(operationName = "division")
    @WebResult(name = "quotient")
    double division(
            @WebParam(name = "dividend") double a,
            @WebParam(name = "divisor") double b);

    @WebMethod(operationName = "power")
    @WebResult(name = "power")
    double power(
            @WebParam(name = "base") double base,
            @WebParam(name = "exponent") double exponent);

    @WebMethod(operationName = "squareRoot")
    @WebResult(name = "sqrRoot")
    double squareRoot(@WebParam(name = "radicand") double number);

    @WebMethod(operationName = "naturalLog")
    @WebResult(name = "natLog")
    double naturalLog(@WebParam(name = "argument") double number);

    @WebMethod(operationName = "maximum")
    @WebResult(name = "max")
    double maximum(@WebParam(name = "numbers") double[] numbers);

    @WebMethod(operationName = "minimum")
    @WebResult(name = "min")
    double minimum(@WebParam(name = "numbers") double[] numbers);

    @WebMethod(operationName = "mean")
    @WebResult(name = "average")
    double mean(@WebParam(name = "numbers") double[] numbers);

    @WebMethod(operationName = "median")
    @WebResult(name = "median")
    double median(@WebParam(name = "numbers") double[] numbers);

    @WebMethod(operationName = "mode")
    @WebResult(name = "mode")
    double mode(@WebParam(name = "numbers") double[] numbers);

    @WebMethod(operationName = "standardDeviation")
    @WebResult(name = "stdDev")
    double standardDeviation(@WebParam(name = "numbers") double[] numbers);
}
