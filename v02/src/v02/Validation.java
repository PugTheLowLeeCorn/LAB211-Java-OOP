package v02;

import java.util.Scanner;

/**
 * Provides input and validation methods for the student management program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class Validation {

    // Scanner reads all input entered from the keyboard
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Inputs a non-empty string.
     *
     * @param message input message
     * @return valid non-empty string
     */
    public String inputString(String message) {
        // Repeat until the user enters a non-empty value
        while (true) {
            // Display the message received from the calling method
            System.out.print(message);
            String value = scanner.nextLine().trim();

            // Return input when it contains actual data after trimming spaces
            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input must not be empty.");
        }
    }

    /**
     * Inputs a valid subject mark from 0 to 10.
     *
     * @param subject subject name used in the input message
     * @return valid mark from 0 to 10
     */
    public double inputMark(String subject) {
        // Repeat until the user enters a numeric mark in the required range
        while (true) {
            // Use subject name to display the corresponding mark prompt
            System.out.print(subject + ": ");
            String input = scanner.nextLine().trim();

            try {
                // Convert the entered String to a double value
                double mark = Double.parseDouble(input);

                // Mark must not be greater than 10
                if (mark > 10) {
                    System.out.println(subject + " is less than equal ten");
                    continue;
                }

                // Mark must not be less than 0
                if (mark < 0) {
                    System.out.println(subject + " is greater than equal zero");
                    continue;
                }

                // Return only after the mark passes all validation conditions
                return mark;
            } catch (NumberFormatException e) {
                // Ask again when input cannot be converted to a number
                System.out.println(subject + " is digit");
            }
        }
    }

    /**
     * Inputs Y or N from the user.
     *
     * @param message input message
     * @return Y or N
     */
    public String inputYesNo(String message) {
        // Repeat until the user enters Y or N
        while (true) {
            // Display the message received from the calling method
            System.out.print(message);
            String choice = scanner.nextLine().trim();

            // Accept both uppercase and lowercase Y/N
            if (choice.equalsIgnoreCase("Y")
                    || choice.equalsIgnoreCase("N")) {
                return choice;
            }

            System.out.println("Please enter Y or N.");
        }
    }
}
