package org.example.calculatorservice;

import jakarta.jws.WebService;
import java.util.Arrays;

/**
 * Implementation of the Calculator Web Service.
 * Provides basic arithmetic and statistical operations on numbers.
 */
@WebService(endpointInterface = "org.example.calculatorservice.Calculator")
public class CalculatorImpl implements Calculator {

    // ============================================
    // Basic Arithmetic Operations
    // ============================================

    @Override
    public double sum(double a, double b) {
        return a + b;
    }

    @Override
    public double subtraction(double a, double b) {
        return a - b;
    }

    @Override
    public double multiplication(double a, double b) {
        return a * b;
    }

    @Override
    public double division(double a, double b) {
        // Note: Division by zero will return Infinity or NaN
        return a / b;
    }

    @Override
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double squareRoot(double number) {
        return Math.sqrt(number);
    }

    @Override
    public double naturalLog(double number) {
        return Math.log(number);
    }

    // ============================================
    // Statistical Operations
    // ============================================

    @Override
    public double maximum(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return Double.NaN;
        }

        double max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    @Override
    public double minimum(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return Double.NaN;
        }

        double min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }

    @Override
    public double mean(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return Double.NaN;
        }

        double sum = 0.0;
        for (double num : numbers) {
            sum += num;
        }
        return sum / numbers.length;
    }

    @Override
    public double median(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return Double.NaN;
        }

        // Sort a copy to avoid modifying the original array
        double[] sorted = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sorted);

        int length = sorted.length;
        if (length % 2 == 0) {
            // Even: average of two middle values
            return (sorted[length / 2 - 1] + sorted[length / 2]) / 2.0;
        } else {
            // Odd: middle value
            return sorted[length / 2];
        }
    }

    @Override
    public double mode(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return Double.NaN;
        }

        double mode = numbers[0];
        int maxCount = 0;

        // O(n²) approach - simple but works for small arrays
        for (double value : numbers) {
            int count = 0;
            for (double number : numbers) {
                if (number == value) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mode = value;
            }
        }
        return mode;
    }

    @Override
    public double standardDeviation(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return Double.NaN;
        }

        double meanValue = mean(numbers);
        double sumOfSquaredDifferences = 0.0;

        for (double num : numbers) {
            double difference = num - meanValue;
            sumOfSquaredDifferences += (difference * difference);
        }

        // Population standard deviation (divide by n)
        // For sample std dev, use (numbers.length - 1) instead
        double variance = sumOfSquaredDifferences / numbers.length;
        return squareRoot(variance);
    }
}