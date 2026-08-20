package s09;

import java.util.Scanner;

/**
 * Provides input and validation methods for the calculator program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 12/08/2026
 */
public class Validation {

    // Scanner is used to read all input from the user
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Checks whether input is a valid number.
     *
     * @param inputVal input value
     * @return number if valid, otherwise null
     */
    public Double checkIn(String inputVal) {
        try {
            // Convert input string to double
            return Double.parseDouble(inputVal);
        } catch (NumberFormatException e) {
            // Return null when input cannot be converted to double
            return null;
        }
    }

    /**
     * Checks whether an operator is valid.
     *
     * @param operator operator entered by user
     * @return corresponding Operator or null if invalid
     */
    public Operator checkOperator(String operator) {
        // Compare entered symbol with supported calculator operators
        switch (operator) {
            case "+":
                return Operator.ADD;
            case "-":
                return Operator.SUBTRACT;
            case "*":
                return Operator.MULTIPLY;
            case "/":
                return Operator.DIVIDE;
            case "^":
                return Operator.POWER;
            case "=":
                return Operator.EQUAL;
            default:
                return null;
        }
    }

    /**
     * Inputs a valid number.
     *
     * @param message input message
     * @return valid number
     */
    public double inputDouble(String message) {
        // Repeat until user enters a valid number
        while (true) {
            System.out.print(message);

            // Check entered value before returning it
            Double value = checkIn(scanner.nextLine());

            // Return when input is a valid number
            if (value != null) {
                return value;
            }

            // Display error when input is not a valid number
            System.out.println("Please input number");
        }
    }

    /**
     * Inputs a valid positive number for BMI calculation.
     *
     * @param message input message
     * @return valid positive number
     */
    public double inputBMI(String message) {
        // Repeat until user enters a valid positive BMI value
        while (true) {
            System.out.print(message);

            // Check whether entered value is numeric
            Double value = checkIn(scanner.nextLine());

            // Reject non-numeric input
            if (value == null) {
                System.out.println("BMI is digit");
                continue;
            }

            // Weight and height must be greater than zero
            if (value <= 0) {
                System.out.println("Value must be greater than 0.");
                continue;
            }

            // Return the valid input value
            return value;
        }
    }

    /**
     * Inputs a valid menu choice in a given range.
     *
     * @param message input message
     * @param min minimum value
     * @param max maximum value
     * @return valid menu choice
     */
    public int inputInRange(String message, int min, int max) {
        // Repeat until user enters an integer inside required range
        while (true) {
            System.out.print(message);

            try {
                // Convert entered value to integer
                int value = Integer.parseInt(scanner.nextLine());

                // Return when value is inside menu range
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // Continue asking when input is not an integer
            }

            // Display error for invalid menu choice
            System.out.println("Please enter a number from "
                    + min + " to " + max + ".");
        }
    }

    /**
     * Inputs an operator from the user.
     *
     * @param message input message
     * @return operator entered by user
     */
    public String inputOperator(String message) {
        // Request operator from user
        System.out.print(message);

        // Remove unnecessary spaces before returning operator
        return scanner.nextLine().trim();
    }
}
