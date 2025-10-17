// Java program to find numbers dividable by 3.

package com.numbers;

// Main class
public class Main {

    // Main method to ru java program
    public static void main(String[] args) {

        // Creating array of numbers
        int [] arr = {78, 90, 43, 76, 34, 35, 12};

        // Checking if numbers are dividable by 3
        for (int index = 0; index < arr.length; index++) {

            // Condition
            if (arr[index] % 3 == 0) {

                // Printing result to console
                System.out.println(arr[index] + " is dividable by 3");
            } else {

                // Printing result to console
                System.out.println(arr[index] + " is not dividable by 3");
            }
        }
    }
}