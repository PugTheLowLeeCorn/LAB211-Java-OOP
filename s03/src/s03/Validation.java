package s03;

import java.util.Scanner;

/**
 * S03 - Insert New Element.
 * Provides input and validation methods for the array insertion program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class Validation {

    // Stores the scanner used to read input from the console.
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Inputs a positive integer from the user.
     *
     * @param message input message
     * @return valid positive integer
     */
    public int inputPositiveInt(String message) {

        // Keep asking until a valid positive integer is entered.
        while (true) {
            System.out.print(message);

            // Read and remove unnecessary spaces from the input.
            String input = scanner.nextLine().trim();

            try {
                // Convert the input string to an integer.
                int number = Integer.parseInt(input);

                // Accept only positive values.
                if (number > 0) {
                    return number;
                }

                System.out.println("Please enter a positive integer.");

            } catch (NumberFormatException e) {
                // Handle input that cannot be converted to an integer.
                System.out.println("Please enter an integer.");
            }
        }
    }

    /**
     * Inputs an integer from the user.
     *
     * @param message input message
     * @return valid integer
     */
    public int inputInt(String message) {

        // Keep asking until a valid integer is entered.
        while (true) {
            System.out.print(message);

            // Read and remove unnecessary spaces from the input.
            String input = scanner.nextLine().trim();

            try {
                // Convert the input string to an integer.
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                // Handle input that cannot be converted to an integer.
                System.out.println("Please enter an integer.");
            }
        }
    }
}
