package s11;

import java.util.Scanner;

/**
 * Provides methods to validate contact input.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class Validation {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Inputs a non-empty string.
     *
     * @param message input message
     * @return valid string
     */
    public String inputString(String message) {
        // Repeat until user enters a non-empty string
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            // Return input when it is not empty
            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty.");
        }
    }

    /**
     * Checks whether input can be converted to an integer.
     *
     * @param inputVal input value
     * @return integer value or null if input is invalid
     */
    public Integer checkInt(String inputVal) {
        try {
            // Convert input string to integer
            return Integer.parseInt(inputVal);
        } catch (NumberFormatException e) {
            // Return null when input is not an integer
            return null;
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
        // Repeat until user enters a value inside range
        while (true) {
            System.out.print(message);

            // Check entered value
            Integer value = checkInt(scanner.nextLine());

            // Check integer value and required range
            if (value != null && value >= min && value <= max) {
                return value;
            }

            System.out.println("Please enter a number from "
                    + min + " to " + max + ".");
        }
    }

    /**
     * Inputs a valid contact ID.
     *
     * @param message input message
     * @return valid integer ID
     */
    public int inputId(String message) {
        // Repeat until user enters an integer ID
        while (true) {
            System.out.print(message);

            // Check entered ID
            Integer value = checkInt(scanner.nextLine());

            // Return ID when input is valid
            if (value != null) {
                return value;
            }

            System.out.println("ID is digit.");
        }
    }

    /**
     * Checks whether phone number follows an accepted format.
     *
     * @param phone phone number
     * @return true if phone format is valid
     */
    public boolean checkPhone(String phone) {
        // Check phone with 10 continuous digits
        if (phone.matches("[0-9]{10}")) {
            return true;
        }

        // Check phone format: 123-456-7890
        if (phone.matches("[0-9]{3}-[0-9]{3}-[0-9]{4}")) {
            return true;
        }

        // Check phone format: 123-456-7890 x1234
        if (phone.matches(
                "[0-9]{3}-[0-9]{3}-[0-9]{4} x[0-9]{4}")) {
            return true;
        }

        // Check phone format: 123-456-7890 ext1234
        if (phone.matches(
                "[0-9]{3}-[0-9]{3}-[0-9]{4} ext[0-9]{4}")) {
            return true;
        }

        // Check phone format: (123)-456-7890
        if (phone.matches(
                "\\([0-9]{3}\\)-[0-9]{3}-[0-9]{4}")) {
            return true;
        }

        // Check phone format: 123.456.7890
        if (phone.matches(
                "[0-9]{3}\\.[0-9]{3}\\.[0-9]{4}")) {
            return true;
        }

        // Check phone format: 123 456 7890
        return phone.matches(
                "[0-9]{3} [0-9]{3} [0-9]{4}");
    }

    /**
     * Inputs a phone number with a valid format.
     *
     * @param message input message
     * @return valid phone number
     */
    public String inputPhone(String message) {
        // Repeat until user enters a valid phone format
        while (true) {
            System.out.print(message);
            String phone = scanner.nextLine().trim();

            // Return phone when format is valid
            if (checkPhone(phone)) {
                return phone;
            }

            // Display accepted phone formats
            System.out.println("Please input Phone flow");
            System.out.println("# 1234567890");
            System.out.println("# 123-456-7890");
            System.out.println("# 123-456-7890 x1234");
            System.out.println("# 123-456-7890 ext1234");
            System.out.println("# (123)-456-7890");
            System.out.println("# 123.456.7890");
            System.out.println("# 123 456 7890");
        }
    }
}
