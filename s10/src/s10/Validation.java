/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s10;

import java.util.Scanner;

/**
 * Provides methods to validate user input.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 10/08/2026
 */
public class Validation {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Checks whether input can be converted to an integer.
     *
     * @param inputVal input value
     * @return integer value or null if input is invalid
     */
    public Integer checkIn(String inputVal) {
        try {
            // Convert input string to integer
            return Integer.parseInt(inputVal);
        } catch (NumberFormatException e) {
            // Return null when input is invalid
            return null;
        }
    }

    /**
     * Inputs an integer value.
     *
     * @param message input message
     * @return valid integer value
     */
    public int inputInt(String message) {
        // Repeat until user enters a valid integer
        while (true) {
            System.out.print(message);

            // Check entered value
            Integer value = checkIn(scanner.nextLine());

            // Check if input is valid
            if (value != null) {
                return value;
            }

            System.out.println("Please enter an integer.");
        }
    }

    /**
     * Inputs a positive integer value.
     *
     * @param message input message
     * @return positive integer value
     */
    public int inputPositiveInt(String message) {
        // Repeat until user enters a positive integer
        while (true) {
            int value = inputInt(message);

            // Check if value is positive
            if (value > 0) {
                return value;
            }

            System.out.println("Value must be greater than 0.");
        }
    }

    /**
     * Inputs an integer value in a given range.
     *
     * @param message input message
     * @param min minimum value
     * @param max maximum value
     * @return valid integer value in range
     */
    public int inputInRange(String message, int min, int max) {
        // Repeat until value is inside required range
        while (true) {
            int value = inputInt(message);

            // Check if value is inside range
            if (value >= min && value <= max) {
                return value;
            }

            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }
}
