package org.interview;

import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Accept array size
            System.out.print("Enter number of words: ");
            int n = sc.nextInt();
            sc.nextLine(); // Consume newline

            if (n <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            // Accept words
            String[] words = new String[n];
            System.out.println("Enter the words:");
            for (int i = 0; i < n; i++) {
                words[i] = sc.nextLine().trim();
            }

            // Group anagrams
            List<List<String>> result = groupAnagrams(words);

            // Output result
            System.out.println("Grouped Anagrams:");
            System.out.println(result);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter valid data.");
        } finally {
            sc.close();
        }

    }

    private static List<List<String>> groupAnagrams(String[] words) {
        if (words == null) {
            return Collections.emptyList();
        }

        // Map to store sorted word as key and list of anagrams as value
        Map<String, List<String>> map = new HashMap<>();

        for (String word : words) {
            if (word == null) continue; // Skip null entries

            // Sort characters in the word to form the key
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            // Add the word to the corresponding anagram group
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        // Return the grouped anagrams as a list of lists
        return new ArrayList<>(map.values());

    }
}
