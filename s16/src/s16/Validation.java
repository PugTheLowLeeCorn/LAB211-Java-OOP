package s16;

import java.util.Scanner;

/**
 * S16 - Shopping program.
 *
 * Provides input validation for the shopping program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class Validation {

    // Stores the scanner used to read input from the console.
    private final Scanner consoleScanner;

    /**
     * Creates a validation object using console input.
     */
    public Validation() {
        // Create a scanner for reading console input.
        consoleScanner = new Scanner(System.in);
    }

    /**
     * Inputs an integer within the given range.
     *
     * @param message input message
     * @param min minimum accepted value
     * @param max maximum accepted value
     * @return valid integer
     */
    public int inputIntInRange(
            String message,
            int min,
            int max) {

        // Keep asking until a valid value is entered.
        while (true) {
            System.out.print(message);

            try {
                // Convert the entered text to an integer.
                int value = Integer.parseInt(
                        consoleScanner.nextLine().trim());

                // Accept the value when it is inside the required range.
                if (value >= min && value <= max) {
                    return value;
                }

                // Reject values outside the required range.
                System.out.println(
                        "Please input a valid number.");

            } catch (NumberFormatException e) {
                // Handle input that cannot be converted to an integer.
                System.out.println(
                        "Please input an integer number.");
            }
        }
    }

    /**
     * Inputs a positive integer within the given maximum.
     *
     * @param message input message
     * @param max maximum accepted value
     * @return valid positive integer
     */
    public int inputPositiveInt(
            String message,
            int max) {

        // Keep asking until a valid positive integer is entered.
        while (true) {
            System.out.print(message);

            try {
                // Convert the entered text to an integer.
                int value = Integer.parseInt(
                        consoleScanner.nextLine().trim());

                // Accept the value when it is positive and within the limit.
                if (value > 0 && value <= max) {
                    return value;
                }

                // Reject zero, negative values and values above the limit.
                System.out.println(
                        "Please input a positive number.");

            } catch (NumberFormatException e) {
                // Handle input that cannot be converted to an integer.
                System.out.println(
                        "Please input an integer number.");
            }
        }
    }

    /**
     * Inputs a non-negative integer within the given maximum.
     *
     * @param message input message
     * @param max maximum accepted value
     * @return valid non-negative integer
     */
    public int inputNonNegativeInt(
            String message,
            int max) {

        // Keep asking until a valid non-negative integer is entered.
        while (true) {
            System.out.print(message);

            try {
                // Convert the entered text to an integer.
                int value = Integer.parseInt(
                        consoleScanner.nextLine().trim());

                // Accept zero and positive values within the limit.
                if (value >= 0 && value <= max) {
                    return value;
                }

                // Reject negative values and values above the limit.
                System.out.println(
                        "Please input a non-negative number.");

            } catch (NumberFormatException e) {
                // Handle input that cannot be converted to an integer.
                System.out.println(
                        "Please input an integer number.");
            }
        }
    }
}
