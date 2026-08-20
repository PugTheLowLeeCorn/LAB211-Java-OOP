package s02;

import java.util.Scanner;

/**
 * Provides input and validation methods for the program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class Validation {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Inputs a valid integer from the user.
     *
     * @param message input message
     * @return valid integer
     */
    public int inputInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                // Convert the input string to an integer
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                // Reject input that cannot be converted to an integer
                System.out.println("Please input an integer number.");
            }
        }
    }

    /**
     * Inputs a positive integer from the user.
     *
     * @param message input message
     * @return valid positive integer
     */
    public int inputPositiveInt(String message) {
        // Repeat until the user enters a positive integer
        while (true) {
            int value = inputInt(message);

            // Return the value when it is greater than zero
            if (value > 0) {
                return value;
            }

            System.out.println("Please input a positive number.");
        }
    }
}
