package com.mmsh.ricemill.backend.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BurmeseFontHelper {
    private static final Pattern VISUAL_ORDER_PATTERN = 
        Pattern.compile("(\\u1031)([\\u1000-\\u1021])([\\u103B-\\u103E]*)");

    /**
     * Fixes Burmese visual-order text into standard Unicode phonetic order.
     * @param input The raw input string from the user/frontend
     * @return A sanitized, proper Unicode string
     */
    public static String normalize(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        // $2: Consonant first, $3: Medials second, $1: 'ေ' Vowel last
        Matcher matcher = VISUAL_ORDER_PATTERN.matcher(input);
        return matcher.replaceAll("$2$3$1");
    }

     public static String generateInitials(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "";
        }

        // Clean up input: Remove brackets, punctuation, and common English honorifics
        String cleaned = name.replaceAll("\\s*\\([^)]*\\)\\s*", " ")
                             .replaceAll("[.,/#!$%^&*;:{}=\\-_`~()]", "")
                             .trim();

        String[] words = cleaned.split("\\s+");
        StringBuilder initials = new StringBuilder();

        // 1. Process as English if it's Latin-based
        if (cleaned.matches("^[a-zA-Z\\s]+$")) {
            for (String word : words) {
                if (word.isEmpty() || isEnglishHonorific(word)) continue;
                initials.append(word.charAt(0));
                if (initials.length() >= 2) break;
            }
            return initials.toString().toUpperCase();
        }

        // 2. Process as Burmese Script
        // Match standard Burmese structural consonants [က-အ]
        Pattern pattern = Pattern.compile("[\\u1000-\\u1021]");
        Matcher matcher = pattern.matcher(cleaned);

        while (matcher.find()) {
            int index = matcher.start();
            String consonant = matcher.group();
            
            // Skip common isolated honorifics like ဦး or ဒေါ်
            if (consonant.equals("ဥ") || consonant.equals("ဒ")) {
                if (cleaned.contains("ဦး") || cleaned.contains("ဒေါ်")) {
                    continue;
                }
            }

            // RULE A: Skip a consonant if it is explicitly killed by a flush Asat (်)
            // (e.g., skips 'င' inside "ခင်" -> ခ + င + ်)
            if (index + 1 < cleaned.length() && cleaned.charAt(index + 1) == '\u103A') {
                continue; 
            }

            // RULE B: STACKED CONSONANTS (Pat Sint)
            // If the next character is the hidden Burmese stacking/subjoining marker \u1039,
            // it means this consonant is just the top structural bridge. Skip it, because 
            // the true syllable consonant is the one stacked directly underneath it!
            // (e.g., inside "စန္ဒာ", 'န' is followed by \u1039, so 'န' is skipped, and 'ဒ' is caught next)
            if (index + 1 < cleaned.length() && cleaned.charAt(index + 1) == '\u1039') {
                continue;
            }

            initials.append(consonant);
            
            // Hard stop at exactly 2 pure syllable initials
            if (initials.length() >= 2) {
                break;
            }
        }

        return initials.toString();
    }

    private static boolean isEnglishHonorific(String word) {
        return word.equalsIgnoreCase("u") || word.equalsIgnoreCase("daw") || 
               word.equalsIgnoreCase("mg") || word.equalsIgnoreCase("dr");
    }
}
