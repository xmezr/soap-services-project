package org.example.client;

import org.example.calculatorservice.Calculator;
import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.URL;
import java.util.Scanner;

/**
 * Client application to consume the Calculator Web Service.
 * Provides an interactive console menu to test all calculator operations.
 */
public class CalculatorClient {
    private static Calculator client;
    private static Scanner scanner;

    public static void main(String[] args) throws Exception {
        // Connect to service
        URL wsdlURL = new URL("http://localhost:8080/calculator?wsdl");
        QName SERVICE_NAME = new QName("http://calculatorservice.example.org/", "CalculatorImplService");
        Service service = Service.create(wsdlURL, SERVICE_NAME);
        client = service.getPort(Calculator.class);

        scanner = new Scanner(System.in);

        System.out.println("=== Calculator SOAP Client ===");

        // Main menu loop
        while (true) {
            showMenu();
            int choice = getIntInput("Choose operation (0 to exit): ");

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            handleOperation(choice);
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--- Operations ---");
        System.out.println("1. Sum");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Power");
        System.out.println("6. Square Root");
        System.out.println("7. Natural Logarithm");
        System.out.println("8. Maximum");
        System.out.println("9. Minimum");
        System.out.println("10. Mean");
        System.out.println("11. Median");
        System.out.println("12. Mode");
        System.out.println("13. Standard Deviation");
        System.out.println("0. Exit");
    }

    private static void handleOperation(int choice) {
        try {
            switch (choice) {
                case 1 -> testSum();
                case 2 -> testSubtraction();
                case 3 -> testMultiplication();
                case 4 -> testDivision();
                case 5 -> testPower();
                case 6 -> testSquareRoot();
                case 7 -> testNaturalLog();
                case 8 -> testMaximum();
                case 9 -> testMinimum();
                case 10 -> testMean();
                case 11 -> testMedian();
                case 12 -> testMode();
                case 13 -> testStandardDeviation();
                default -> System.out.println("Invalid option!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void testSum() {
        double a = getDoubleInput("Enter first addend: ");
        double b = getDoubleInput("Enter second addend: ");
        double result = client.sum(a, b);
        System.out.println("Result: " + result);
    }

    private static void testSubtraction() {
        double a = getDoubleInput("Enter minuend: ");
        double b = getDoubleInput("Enter subtrahend: ");
        double result = client.subtraction(a, b);
        System.out.println("Difference: " + result);
    }

    private static void testMultiplication() {
        double a = getDoubleInput("Enter first factor: ");
        double b = getDoubleInput("Enter second factor: ");
        double result = client.multiplication(a, b);
        System.out.println("Product: " + result);
    }

    private static void testDivision() {
        double a = getDoubleInput("Enter dividend: ");
        double b = getDoubleInput("Enter divisor: ");

        if (b == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return;
        }

        double result = client.division(a, b);
        System.out.println("Quotient: " + result);
    }

    private static void testPower() {
        double a = getDoubleInput("Enter base: ");
        double b = getDoubleInput("Enter exponent: ");
        double result = client.power(a, b);
        System.out.println("Power: " + result);
    }

    private static void testSquareRoot() {
        double a = getDoubleInput("Enter radicand: ");
        double result = client.squareRoot(a);
        System.out.println("Square Root: " + result);
    }

    private static void testNaturalLog() {
        double a = getDoubleInput("Enter argument: ");
        double result = client.naturalLog(a);
        System.out.println("Natural Log: " + result);
    }

    private static void testMaximum() {
        double max = client.maximum(getDoubleInputs());
        System.out.println("Maximum: " + max);
    }

    private static void testMinimum() {
        double min = client.minimum(getDoubleInputs());
        System.out.println("Minimum: " + min);
    }

    private static void testMean() {
        double mean = client.mean(getDoubleInputs());
        System.out.println("Average: " + mean);
    }
    private static void testMedian() {
        double median = client.median(getDoubleInputs());
        System.out.println("Median: " + median);
    }

    private static void testMode() {
        double mode = client.mode(getDoubleInputs());
        System.out.println("Mode: " + mode);
    }

    private static void testStandardDeviation() {
        double standardDeviation = client.standardDeviation(getDoubleInputs());
        System.out.println("Standard Deviation: " + standardDeviation);
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine(); // Clear buffer
                return value;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter an integer.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = scanner.nextDouble();
                scanner.nextLine(); // Clear buffer
                return value;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    private static double[] getDoubleInputs() {
        int length = getIntInput("How many numbers? ");

        if (length <= 0) {
            System.out.println("Array size must be positive. Using default size 1.");
            length = 1;
        }

        double[] array = new double[length];

        for (int i = 0; i < length; i++)
            array[i] = getDoubleInput("Enter number " + (i + 1) + ": ");


        return array;
    }
}