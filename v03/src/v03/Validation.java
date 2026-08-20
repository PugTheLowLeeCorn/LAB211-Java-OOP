package v03;

import java.util.Scanner;

/**
 * Provides methods to validate user input.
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
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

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
            return Integer.parseInt(inputVal);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Checks whether input can be converted to a double.
     *
     * @param inputVal input value
     * @return double value or null if input is invalid
     */
    public Double checkDouble(String inputVal) {
        try {
            return Double.parseDouble(inputVal);
        } catch (NumberFormatException e) {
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
        while (true) {
            System.out.print(message);
            Integer value = checkInt(scanner.nextLine());

            if (value != null && value >= min && value <= max) {
                return value;
            }

            System.out.println("Please enter a number from "
                    + min + " to " + max + ".");
        }
    }

    /**
     * Inputs a positive double value.
     *
     * @param message input message
     * @return positive double value
     */
    public double inputPositiveDouble(String message) {
        while (true) {
            System.out.print(message);
            Double value = checkDouble(scanner.nextLine());

            if (value != null && value > 0) {
                return value;
            }

            System.out.println("Value must be a number greater than 0.");
        }
    }
}
