package org.example.calculatorservice;

import jakarta.xml.ws.Endpoint;

public class CalculatorServer {
    public static void main(String[] args) {
        Calculator calculator = new CalculatorImpl();
        String address = "http://localhost:8080/calculator";
        Endpoint.publish(address, calculator);
        System.out.println("Calculator service is running at: " + address);
        System.out.println("WSDL available at: " + address + "?wsdl");
    }
}
