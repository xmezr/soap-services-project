package org.example.textanalyzerservice;

import jakarta.jws.WebService;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Implementation of the TextAnalyzer Web Service.
 * Provides statistical analysis and modification utilities for text strings.
 */
@WebService(endpointInterface = "org.example.textanalyzerservice.TextAnalyzer")
public class TextAnalyzerImpl implements TextAnalyzer {

    /**
     * Helper method to clean and tokenize text.
     * Removes non-alphanumeric characters (preserving accents) and splits by whitespace.
     * @param str The raw input string.
     * @return An array of cleaned, lowercase words.
     */
    private String[] getCleanWords(String str) {
        if (str == null || str.isEmpty()) {
            return new String[0];
        }
        // Normalize: Lowercase -> Replace non-alphanumeric chars (except accents) with space -> Trim -> Split
        String cleaned = str.toLowerCase().replaceAll("[^a-záéíóúñ0-9]", " ");
        return cleaned.trim().split("\\s+");
    }

    @Override
    public int countWords(String str) {
        if (str == null || str.length() == 0) return 0;

        int wordCount = 0;
        boolean isWord = false;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // Ignore backslashes entirely
            if (c == '\\') continue;

            // Check if character is part of a word (letter or digit)
            if (Character.isLetterOrDigit(c)) {
                if (!isWord) {
                    wordCount++;
                    isWord = true;
                }
            } else {
                isWord = false;
            }
        }
        return wordCount;
    }

    @Override
    public int countCharacters(String str) {
        // Returns total length including whitespace and punctuation
        if (str == null) return 0;
        return str.length();
    }

    @Override
    public int countPhrases(String str) {
        if (str == null || str.length() == 0) return 0;

        int phraseCount = 0;
        boolean hasContent = false;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // Check for Phrase Terminators (., !, ?, ;)
            if (c == '.' || c == '!' || c == '?' || c == ';') {
                if (hasContent) {
                    phraseCount++;
                    hasContent = false;
                }
            }
            // Check for actual content (ignoring whitespace)
            else if (!Character.isWhitespace(c)) {
                hasContent = true;
            }
        }

        // Count the final phrase if the string doesn't end with punctuation
        if (hasContent) {
            phraseCount++;
        }

        return phraseCount;
    }

    @Override
    public int countWordOccurrences(String text, String word) {
        if (text == null || word == null) return 0;

        String[] words = getCleanWords(text);
        String searchTarget = word.toLowerCase();
        int count = 0;

        for (String w : words) {
            if (w.equals(searchTarget)) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String getMostUsedWord(String text) {
        String[] words = getCleanWords(text);
        if (words.length == 0 || (words.length == 1 && words[0].isEmpty())) return "";

        Map<String, Integer> frequencyMap = new HashMap<>();
        String mostUsed = "";
        int maxCount = 0;

        for (String w : words) {
            int count = frequencyMap.getOrDefault(w, 0) + 1;
            frequencyMap.put(w, count);

            if (count > maxCount) {
                maxCount = count;
                mostUsed = w;
            }
        }
        return mostUsed;
    }

    @Override
    public String getLeastUsedWord(String text) {
        String[] words = getCleanWords(text);
        if (words.length == 0 || (words.length == 1 && words[0].isEmpty())) return "";

        Map<String, Integer> frequencyMap = new HashMap<>();

        // Build frequency map
        for (String w : words) {
            frequencyMap.put(w, frequencyMap.getOrDefault(w, 0) + 1);
        }

        // Find minimum
        String leastUsed = "";
        int minCount = Integer.MAX_VALUE;

        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() < minCount) {
                minCount = entry.getValue();
                leastUsed = entry.getKey();
            }
        }
        return leastUsed;
    }

    @Override
    public String replaceWord(String text, String target, String replacement) {
        if (text == null || target == null || replacement == null) return "";

        // Use Regex with Word Boundaries (\b) to ensure we replace whole words only.
        // (?i) flag enables case-insensitive matching for the target.
        // Pattern.quote() ensures the target string is treated as literal text, not regex commands.
        return text.replaceAll("(?i)\\b" + Pattern.quote(target) + "\\b", replacement);
    }
}