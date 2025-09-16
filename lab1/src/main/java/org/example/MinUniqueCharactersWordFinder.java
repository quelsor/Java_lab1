package org.example;

public class MinUniqueCharactersWordFinder {
    public static String find(String input) {
        if (input == null) {
            return null;
        }

        String[] words = splitIntoWords(input);

        return findMinUniqueCharWord(words);
    }

    private static String[] splitIntoWords(String input) {
        return input.split("\\s+");
    }

    private static String findMinUniqueCharWord(String[] words) {
        String minWord = null;
        int minUniqueCount = Integer.MAX_VALUE;

        for (String word : words) {
            int uniqueCount = countUniqueCharacters(word);
            if (uniqueCount < minUniqueCount && uniqueCount != 0) {
                minUniqueCount = uniqueCount;
                minWord = word;
            }
        }

        return minWord;
    }

    private static int countUniqueCharacters(String word) {
        return Math.toIntExact(word.chars().distinct().count());
    }
}
