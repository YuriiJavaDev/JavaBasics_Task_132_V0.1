package com.yurii.pavlenko;

/**
 * Locates a substring's starting position within a phrase.
 */
public class Solution {
    public static void main(String[] args) {
        // Define the target phrase
        String phrase = "I love programming in Java";

        // Use indexOf() to find the "coordinates" of the word "Java"
        // The method will count every character, including spaces, starting from 0.
        int position = phrase.indexOf("Java");

        // Print the starting index
        System.out.println("The word Java in the given string starts with the character 'J' which has the index: " + position);
    }
}