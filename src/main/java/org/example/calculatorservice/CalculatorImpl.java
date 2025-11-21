package org.example.calculatorservice;

import jakarta.jws.WebService;

import java.util.Arrays;

@WebService(endpointInterface = "org.example.calculatorservice.Calculator")
public class CalculatorImpl implements Calculator {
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
        return a / b;
    }

    @Override
    public double power(double base, double exponent) {
        return  Math.pow(base, exponent);
    }

    @Override
    public double squareRoot(double number) {
        return Math.sqrt(number);
    }

    @Override
    public double naturalLog(double number) {
        return Math.log(number);
    }

    @Override
    public double maximum(double[] numbers) {
        double max = numbers[0];
        for (int i = 1; i < numbers.length; i++)
            if (numbers[i] > max)
                max = numbers[i];
        return max;
    }

    @Override
    public double minimum(double[] numbers) {
        double min = numbers[0];
        for (int i = 1; i < numbers.length; i++)
            if (numbers[i] < min)
                min = numbers[i];
        return min;
    }

    @Override
    public double mean(double[] numbers) {
        double mean = 0.0;
        for (int i = 0; i < numbers.length; i++)
            mean += numbers[i];
        mean /= numbers.length;
        return mean;
    }

    @Override
    public double median(double[] numbers) {
        Arrays.sort(numbers);
        double median;
        if (numbers.length % 2 == 0)
            median = ((double)numbers[numbers.length/2] + (double)numbers[numbers.length/2 - 1])/2;
        else
            median = (double) numbers[numbers.length/2];
        return median;
    }

    @Override
    public double mode(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return Double.NaN; // Standard way to represent "Not a Number" in result
        }

        double mode = numbers[0];
        int maxCount = 0;

        // Nested loop approach (simpler to write, but slower: O(N^2))
        // Better for very small arrays if you don't want to import HashMap.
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
            return 0.0; // Return 0 or NaN depending on your error handling preference
        }

        // 1. Get the mean using your existing method
        double meanValue = mean(numbers);

        double sumOfSquaredDifferences = 0.0;

        // 2. Calculate sum of squares: (x - mean)^2
        for (double num : numbers) {
            double difference = num - meanValue;

            // We square the difference. You can use your power(diff, 2) method here
            // or simple multiplication for efficiency.
            sumOfSquaredDifferences += (difference * difference);
        }

        // 3. Calculate Variance
        // Note: Use data.length for Population Standard Deviation.
        // Use (data.length - 1) if you specifically need Sample Standard Deviation.
        double variance = sumOfSquaredDifferences / numbers.length;

        // 4. Return the square root of the variance using your existing method
        return squareRoot(variance);
    }
}
