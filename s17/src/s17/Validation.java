package s17;

import java.util.Scanner;

/**
 * Provides input validation for the person management program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class Validation {

    // Stores the scanner used to read console input.
    private final Scanner consoleScanner;

    /**
     * Creates a validation object using console input.
     */
    public Validation() {
        // Create a scanner for reading console input.
        consoleScanner = new Scanner(System.in);
    }

    /**
     * Inputs a valid person name.
     *
     * @param message input message
     * @return valid person name
     */
    public String inputName(String message) {

        // Keep asking until a valid name is entered.
        while (true) {
            String name = inputLine(message).trim();

            // Reject an empty name.
            if (name.isEmpty()) {
                System.out.println(
                        "Input cannot be empty.");
                continue;
            }

            boolean valid = true;

            // Check every character in the name.
            for (int i = 0; i < name.length(); i++) {
                char character = name.charAt(i);

                // Only letters and spaces are accepted.
                if (!Character.isLetter(character)
                        && character != ' ') {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return name;
            }

            // Reject names containing numbers or special characters.
            System.out.println(
                    "Name must contain only letters and spaces.");
        }
    }

    /**
     * Inputs a non-empty string.
     *
     * @param message input message
     * @return valid string
     */
    public String inputString(String message) {

        // Keep asking until a non-empty value is entered.
        while (true) {
            String input = inputLine(message).trim();

            if (!input.isEmpty()) {
                return input;
            }

            // Reject an empty input.
            System.out.println(
                    "Input cannot be empty.");
        }
    }

    /**
     * Reads one line from the console.
     *
     * @param message input message
     * @return entered text
     */
    public String inputLine(String message) {
        // Display the input message and read one line.
        System.out.print(message);
        return consoleScanner.nextLine();
    }
}
