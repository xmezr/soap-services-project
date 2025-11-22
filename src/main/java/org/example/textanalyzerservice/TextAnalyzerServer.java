package org.example.textanalyzerservice;

import jakarta.xml.ws.Endpoint;

public class TextAnalyzerServer {
    public static void main(String[] args) {
        // Define the URL where the service will be hosted
        // Note: Using port 8081 to avoid conflicts if Calculator runs on 8080
        String address = "http://localhost:8081/textanalyzer";

        System.out.println("Starting Text Analyzer Service...");
        System.out.println("  Address: " + address);
        System.out.println("  WSDL: " + address + "?wsdl");

        // Create the implementation instance and publish it
        TextAnalyzer implementor = new TextAnalyzerImpl();
        Endpoint.publish(address, implementor);
        System.out.println("Text Analyzer Service is running!");
        System.out.println("Press Ctrl+C to stop.");
    }
}
