package s04;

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
        // Repeat until the user enters a valid integer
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
     * Inputs a valid array size from the user.
     *
     * @param message input message
     * @return valid array size
     */
    public int inputArraySize(String message) {
        // Repeat until the user enters a valid array size
        while (true) {
            int size = inputInt(message);

            // Accept the array size from 1 to 100
            if (size >= 1 && size <= 100) {
                return size;
            }

            System.out.println("Array size must be from 1 to 100.");
        }
    }
}
