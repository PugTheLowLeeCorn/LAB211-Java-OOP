/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s07;

import java.util.Scanner;

/**
 * Program to search a value in an array using Linear Search.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 10/08/2026
 */
public class S07 {

    /**
     * Main method controls the program flow.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Variable stores array size
        int size = 0;

        // Variable checks valid input
        boolean valid;

        // Loop until user enters a valid array size
        do {
            // Reset validation status
            valid = true;

            try {
                // Request user to enter array size
                System.out.print("Enter number of array: ");

                // Convert input string to integer
                size = Integer.parseInt(scanner.nextLine());

                // Check if array size is positive
                if (size <= 0) {
                    // Display error when array size is invalid
                    System.out.println("Array size must be greater than 0.");
                    valid = false;
                }

            } catch (NumberFormatException e) {
                // Display error when input is not an integer
                System.out.println("Array size must be an integer.");
                valid = false;
            }

        } while (!valid);

        // Create MyArray object with entered size
        MyArray myArray = new MyArray(size);

        // Generate random values for the array
        myArray.generateArray();

        // Variable stores search value
        int searchValue = 0;

        // Loop until user enters a valid search value
        do {
            // Reset validation status
            valid = true;

            try {
                // Request user to enter search value
                System.out.print("Enter search value: ");

                // Convert input string to integer
                searchValue = Integer.parseInt(
                        scanner.nextLine());

            } catch (NumberFormatException e) {
                // Display error when input is not an integer
                System.out.println("Search value must be an integer.");
                valid = false;
            }

        } while (!valid);

        // Display generated array
        System.out.print("The array: ");
        myArray.displayArray();

        // Create LinearSearch object
        LinearSearch linearSearch = new LinearSearch();

        // Search value in MyArray using Linear Search
        int index = linearSearch.search(
                myArray,
                searchValue
        );

        // Check if search value was found
        if (index != -1) {
            // Display index when value is found
            System.out.println(
                    "Found " + searchValue
                    + " at index: " + index
            );
        } else {
            // Display message when value is not found
            System.out.println(searchValue + " is not found in the array."
            );
        }
    }
}
