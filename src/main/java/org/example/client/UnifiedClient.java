package org.example.client;

import org.example.calculatorservice.Calculator;
import org.example.textanalyzerservice.TextAnalyzer;
import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.URL;
import java.util.Scanner;

/**
 * Unified client application that consumes both Calculator and TextAnalyzer Web Services.
 * Provides an interactive console menu to test all operations from both services.
 */
public class UnifiedClient {
    private static Calculator calculatorClient;
    private static TextAnalyzer textAnalyzerClient;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);

        System.out.println("=== SOAP Services Unified Client ===");
        System.out.println("Connecting to services...");

        try {
            // Connect to Calculator Service
            connectCalculatorService();
            System.out.println("Connected to Calculator Service");

            // Connect to TextAnalyzer Service
            connectTextAnalyzerService();
            System.out.println("Connected to TextAnalyzer Service");

            // Main menu loop
            while (true) {
                showMainMenu();
                int choice = getIntInput("Choose service (0 to exit): ");

                if (choice == 0) {
                    System.out.println("Goodbye!");
                    break;
                } else if (choice == 1) {
                    calculatorMenu();
                } else if (choice == 2) {
                    textAnalyzerMenu();
                } else {
                    System.out.println("Invalid option!");
                }
            }
        } catch (Exception e) {
            System.err.println("Error connecting to services: " + e.getMessage());
            System.err.println("Make sure both servers are running:");
            System.err.println("  - Calculator: http://localhost:8080/calculator");
            System.err.println("  - TextAnalyzer: http://localhost:8081/textanalyzer");
        } finally {
            scanner.close();
        }
    }

    // ============================================
    // Service Connection Methods
    // ============================================

    private static void connectCalculatorService() throws Exception {
        URL wsdlURL = new URL("http://localhost:8080/calculator?wsdl");
        QName serviceName = new QName("http://calculatorservice.example.org/", "CalculatorImplService");
        Service service = Service.create(wsdlURL, serviceName);
        calculatorClient = service.getPort(Calculator.class);
    }

    private static void connectTextAnalyzerService() throws Exception {
        URL wsdlURL = new URL("http://localhost:8081/textanalyzer?wsdl");
        QName serviceName = new QName("http://textanalyzerservice.example.org/", "TextAnalyzerImplService");
        Service service = Service.create(wsdlURL, serviceName);
        textAnalyzerClient = service.getPort(TextAnalyzer.class);
    }

    // ============================================
    // Main Menu
    // ============================================

    private static void showMainMenu() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║    SOAP Services Main Menu         ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("1. Calculator Service");
        System.out.println("2. Text Analyzer Service");
        System.out.println("0. Exit");
    }

    // ============================================
    // Calculator Service Menu
    // ============================================

    private static void calculatorMenu() {
        while (true) {
            showCalculatorMenu();
            int choice = getIntInput("Choose operation (0 to go back): ");

            if (choice == 0) {
                break;
            }

            handleCalculatorOperation(choice);
        }
    }

    private static void showCalculatorMenu() {
        System.out.println("\n--- Calculator Operations ---");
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
        System.out.println("0. Back to Main Menu");
    }

    private static void handleCalculatorOperation(int choice) {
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

    // Calculator operation implementations
    private static void testSum() {
        double a = getDoubleInput("Enter first addend: ");
        double b = getDoubleInput("Enter second addend: ");
        double result = calculatorClient.sum(a, b);
        System.out.println(" Result: " + result);
    }

    private static void testSubtraction() {
        double a = getDoubleInput("Enter minuend: ");
        double b = getDoubleInput("Enter subtrahend: ");
        double result = calculatorClient.subtraction(a, b);
        System.out.println(" Difference: " + result);
    }

    private static void testMultiplication() {
        double a = getDoubleInput("Enter first factor: ");
        double b = getDoubleInput("Enter second factor: ");
        double result = calculatorClient.multiplication(a, b);
        System.out.println(" Product: " + result);
    }

    private static void testDivision() {
        double a = getDoubleInput("Enter dividend: ");
        double b = getDoubleInput("Enter divisor: ");

        if (b == 0) {
            System.out.println(" Error: Cannot divide by zero!");
            return;
        }

        double result = calculatorClient.division(a, b);
        System.out.println(" Quotient: " + result);
    }

    private static void testPower() {
        double a = getDoubleInput("Enter base: ");
        double b = getDoubleInput("Enter exponent: ");
        double result = calculatorClient.power(a, b);
        System.out.println(" Power: " + result);
    }

    private static void testSquareRoot() {
        double a = getDoubleInput("Enter radicand: ");
        double result = calculatorClient.squareRoot(a);
        System.out.println(" Square Root: " + result);
    }

    private static void testNaturalLog() {
        double a = getDoubleInput("Enter argument: ");
        double result = calculatorClient.naturalLog(a);
        System.out.println(" Natural Log: " + result);
    }

    private static void testMaximum() {
        double max = calculatorClient.maximum(getDoubleInputs());
        System.out.println(" Maximum: " + max);
    }

    private static void testMinimum() {
        double min = calculatorClient.minimum(getDoubleInputs());
        System.out.println(" Minimum: " + min);
    }

    private static void testMean() {
        double mean = calculatorClient.mean(getDoubleInputs());
        System.out.println(" Average: " + mean);
    }

    private static void testMedian() {
        double median = calculatorClient.median(getDoubleInputs());
        System.out.println(" Median: " + median);
    }

    private static void testMode() {
        double mode = calculatorClient.mode(getDoubleInputs());
        System.out.println(" Mode: " + mode);
    }

    private static void testStandardDeviation() {
        double stdDev = calculatorClient.standardDeviation(getDoubleInputs());
        System.out.println(" Standard Deviation: " + stdDev);
    }

    // ============================================
    // Text Analyzer Service Menu
    // ============================================

    private static void textAnalyzerMenu() {
        while (true) {
            showTextAnalyzerMenu();
            int choice = getIntInput("Choose operation (0 to go back): ");

            if (choice == 0) {
                break;
            }

            handleTextAnalyzerOperation(choice);
        }
    }

    private static void showTextAnalyzerMenu() {
        System.out.println("\n--- Text Analyzer Operations ---");
        System.out.println("1. Count Words");
        System.out.println("2. Count Characters");
        System.out.println("3. Count Phrases");
        System.out.println("4. Count Word Occurrences");
        System.out.println("5. Most Used Word");
        System.out.println("6. Least Used Word");
        System.out.println("7. Replace Word");
        System.out.println("0. Back to Main Menu");
    }

    private static void handleTextAnalyzerOperation(int choice) {
        try {
            switch (choice) {
                case 1 -> testCountWords();
                case 2 -> testCountCharacters();
                case 3 -> testCountPhrases();
                case 4 -> testCountWordOccurrences();
                case 5 -> testMostUsedWord();
                case 6 -> testLeastUsedWord();
                case 7 -> testReplaceWord();
                default -> System.out.println("Invalid option!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Text Analyzer operation implementations
    private static void testCountWords() {
        String text = getStringInput("Enter text: ");
        int count = textAnalyzerClient.countWords(text);
        System.out.println(" Word count: " + count);
    }

    private static void testCountCharacters() {
        String text = getStringInput("Enter text: ");
        int count = textAnalyzerClient.countCharacters(text);
        System.out.println(" Character count: " + count);
    }

    private static void testCountPhrases() {
        String text = getStringInput("Enter text: ");
        int count = textAnalyzerClient.countPhrases(text);
        System.out.println(" Phrase count: " + count);
    }

    private static void testCountWordOccurrences() {
        String text = getStringInput("Enter text: ");
        String word = getStringInput("Enter word to find: ");
        int count = textAnalyzerClient.countWordOccurrences(text, word);
        System.out.println(" Occurrences of '" + word + "': " + count);
    }

    private static void testMostUsedWord() {
        String text = getStringInput("Enter text: ");
        String result = textAnalyzerClient.getMostUsedWord(text);
        System.out.println(" Most used word: " + (result != null ? result : "N/A"));
    }

    private static void testLeastUsedWord() {
        String text = getStringInput("Enter text: ");
        String result = textAnalyzerClient.getLeastUsedWord(text);
        System.out.println(" Least used word: " + (result != null ? result : "N/A"));
    }

    private static void testReplaceWord() {
        String text = getStringInput("Enter text: ");
        String target = getStringInput("Word to replace: ");
        String replacement = getStringInput("Replacement: ");
        String result = textAnalyzerClient.replaceWord(text, target, replacement);
        System.out.println(" Result: " + result);
    }

    // ============================================
    // Input Helper Methods
    // ============================================

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine(); // Clear buffer
                return value;
            } catch (java.util.InputMismatchException e) {
                System.out.println(" Invalid input! Please enter an integer.");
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
                System.out.println(" Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static double[] getDoubleInputs() {
        int length = getIntInput("How many numbers? ");

        if (length <= 0) {
            System.out.println("Array size must be positive. Using default size 1.");
            length = 1;
        }

        double[] array = new double[length];

        for (int i = 0; i < length; i++) {
            array[i] = getDoubleInput("Enter number " + (i + 1) + ": ");
        }

        return array;
    }
}