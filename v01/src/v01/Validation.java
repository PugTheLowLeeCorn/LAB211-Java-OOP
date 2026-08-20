package v01;

import java.util.Scanner;

/**
 * Provides input and validation methods for the number conversion program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 18/08/2026
 */
public class Validation {

    // Scanner reads all input entered from the keyboard
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Inputs a valid base number.
     *
     * @param message input message
     * @return selected base
     */
    public int inputBase(String message) {
        while (true) {
            System.out.println("1. Binary");
            System.out.println("2. Decimal");
            System.out.println("3. Hexadecimal");

            System.out.print(message + ": ");
            String input = scanner.nextLine().trim();

            try {
                // Convert menu choice to integer
                int choice = Integer.parseInt(input);

                // Return corresponding base
                if (choice == 1) {
                    return 2;
                }

                if (choice == 2) {
                    return 10;
                }

                if (choice == 3) {
                    return 16;
                }

                System.out.println(
                        "Please choose 1, 2 or 3.");
            } catch (NumberFormatException e) {
                // Ask again when input is not an integer
                System.out.println(
                        "Please enter an integer.");
            }
        }
    }

    /**
     * Inputs a valid number according to the selected base.
     *
     * @param message input message
     * @param base selected base
     * @return valid number
     */
    public String inputNumber(String message, int base) {
        while (true) {
            // Display the message received from the calling method
            System.out.print(message);
            String value = scanner.nextLine().trim();

            // Input must not be empty
            if (value.isEmpty()) {
                System.out.println(
                        "Input must not be empty.");
                continue;
            }

            // Check whether the value matches the selected base
            if (isValidNumber(value, base)) {
                return value.toUpperCase();
            }

            System.out.println(
                    "Invalid number for the selected base.");
        }
    }

    /**
     * Checks whether a number is valid for the selected base.
     *
     * @param value number to check
     * @param base selected base
     * @return true if valid, otherwise false
     */
    private boolean isValidNumber(String value, int base) {
        // Binary accepts only 0 and 1
        if (base == 2) {
            return value.matches("[01]+");
        }

        // Decimal accepts only digits from 0 to 9
        if (base == 10) {
            return value.matches("[0-9]+");
        }

        // Hexadecimal accepts digits and letters from A to F
        if (base == 16) {
            return value.matches("[0-9a-fA-F]+");
        }

        return false;
    }

    /**
     * Inputs Y or N from the user.
     *
     * @param message input message
     * @return Y or N
     */
    public String inputYesNo(String message) {
        while (true) {
            // Display the message received from the calling method
            System.out.print(message);
            String choice = scanner.nextLine().trim();

            // Accept both uppercase and lowercase Y/N
            if (choice.equalsIgnoreCase("Y")
                    || choice.equalsIgnoreCase("N")) {
                return choice;
            }

            System.out.println(
                    "Please enter Y or N.");
        }
    }
}