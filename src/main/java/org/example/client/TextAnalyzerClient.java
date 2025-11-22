package org.example.textanalyzerservice;

import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

/**
 * Client application to consume the TextAnalyzer Web Service.
 * Allows user to input text and select operations via console.
 */
public class TextAnalyzerClient {

    public static void main(String[] args) throws MalformedURLException {
        // Define WSDL URL and Service QName
        URL wsdlURL = new URL("http://localhost:8081/textanalyzer?wsdl");
        // Namespace is typically the package name reversed.
        // Ensure this matches the targetNamespace in the generated WSDL.
        QName serviceName = new QName("http://textanalyzerservice.example.org/", "TextAnalyzerImplService");

        // Create Service and get Port (Proxy)
        Service service = Service.create(wsdlURL, serviceName);
        TextAnalyzer client = service.getPort(TextAnalyzer.class);

        // User Interface Loop
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Text Analyzer SOAP Client ===");

        while (true) {
            System.out.println("\nEnter text to analyze (or 'exit' to quit):");
            String input = scanner.nextLine();

            if ("exit".equalsIgnoreCase(input)) break;

            System.out.println("Select Operation:");
            System.out.println("1. Count Words");
            System.out.println("2. Count Characters");
            System.out.println("3. Count Phrases");
            System.out.println("4. Count Occurrences of a Word");
            System.out.println("5. Most Used Word");
            System.out.println("6. Least Used Word");
            System.out.println("7. Replace Word");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Words: " + client.countWords(input));
                    break;
                case 2:
                    System.out.println("Characters: " + client.countCharacters(input));
                    break;
                case 3:
                    System.out.println("Phrases: " + client.countPhrases(input));
                    break;
                case 4:
                    System.out.print("Enter word to find: ");
                    String word = scanner.nextLine();
                    System.out.println("Occurrences: " + client.countWordOccurrences(input, word));
                    break;
                case 5:
                    System.out.println("Most used: " + client.getMostUsedWord(input));
                    break;
                case 6:
                    System.out.println("Least used: " + client.getLeastUsedWord(input));
                    break;
                case 7:
                    System.out.print("Word to replace: ");
                    String target = scanner.nextLine();
                    System.out.print("Replacement: ");
                    String replacement = scanner.nextLine();
                    System.out.println("Result: " + client.replaceWord(input, target, replacement));
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}