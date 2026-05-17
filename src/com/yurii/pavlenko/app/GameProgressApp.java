package com.yurii.pavlenko.app;

import java.util.Arrays;

/**
 * Application for tracking and printing player level progression using Java Streams.
 */
public class GameProgressApp {

    public static void main(String[] args) {
        // Create a sequence of levels as an array of integers
        int[] levels = {1, 2, 3, 4, 5};

        System.out.println("=== Hero's Journey: Completed Levels ===");

        // Convert the array into an IntStream
        // Use forEach to process each level individually
        // We use a lambda expression here to build a rich, contextual console output
        Arrays.stream(levels).forEach(level -> System.out.println("Level " + level + " Completed"));
    }
}