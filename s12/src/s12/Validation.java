/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s12;

import java.util.Scanner;

/**
 * Provides reusable methods to validate user input.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 11/08/2026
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
        // Repeat until input is not empty
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input must not be empty.");
        }
    }

    /**
     * Inputs a valid student name without numbers.
     *
     * @param message input message
     * @return valid student name
     */
    public String inputName(String message) {
        // Repeat until name is not empty and does not contain digits
        while (true) {
            System.out.print(message);
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Input must not be empty.");
                continue;
            }

            // Reject student name containing any digit from 0 to 9
            if (name.matches(".*[0-9].*")) {
                System.out.println("Name must not contain numbers.");
                continue;
            }

            return name;
        }
    }

    /**
     * Inputs a student mark from 0 to 100.
     *
     * @param message input message
     * @return valid mark from 0 to 100
     */
    public float inputFloat(String message) {
        // Repeat until user enters a valid mark from 0 to 100
        while (true) {
            System.out.print(message);

            try {
                float value = Float.parseFloat(scanner.nextLine());

                // Check mark range from 0 to 100
                if (value < 0 || value > 100) {
                    System.out.println("Mark must be from 0 to 100.");
                    continue;
                }

                return value;
            } catch (NumberFormatException e) {
                System.out.println("Mark must be a number.");
            }
        }
    }

    /**
     * Inputs Y or N.
     *
     * @param message input message
     * @return Y or N
     */
    public String inputYesNo(String message) {
        // Repeat until user enters Y or N
        while (true) {
            System.out.print(message);
            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("Y") || choice.equalsIgnoreCase("N")) {
                return choice;
            }

            System.out.println("Please enter Y or N.");
        }
    }
}
