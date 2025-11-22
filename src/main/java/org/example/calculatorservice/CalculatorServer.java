package org.example.calculatorservice;

import jakarta.xml.ws.Endpoint;

/**
 * Server application that publishes the Calculator Web Service.
 * Runs on http://localhost:8080/calculator
 */
public class CalculatorServer {
    public static void main(String[] args) {
        // Create service implementation
        Calculator calculator = new CalculatorImpl();

        // Define endpoint address
        String address = "http://localhost:8080/calculator";

        // Publish the service
        Endpoint.publish(address, calculator);

        // Confirmation messages
        System.out.println("Calculator service is running!");
        System.out.println("  Address: " + address);
        System.out.println("  WSDL: " + address + "?wsdl");
        System.out.println("Press Ctrl+C to stop the server.");
    }
}