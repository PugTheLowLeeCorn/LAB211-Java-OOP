/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s08;

import java.util.Scanner;

/**
 * Program to check phone number, email and date format.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 08/10/2026
 */
public class S08 {

    /**
     * Main method controls the validation program.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Create Validation object
        Validation validation = new Validation();

        // Variable stores user input
        String input;

        // Variable stores validation error message
        String error;

        // Display program title
        System.out.println("====== Validate Program ======");

        // Loop until user inputs valid phone number
        do {
            // Request user to input phone number
            System.out.print("Phone number: ");

            // Store entered phone number
            input = scanner.nextLine();

            // Check phone number
            error = validation.checkPhone(input);

            // Check if phone contains error
            if (!error.isEmpty()) {
                // Display phone error message
                System.out.println(error);
            }

        } while (!error.isEmpty());

        // Loop until user inputs valid email
        do {
            // Request user to input email
            System.out.print("Email: ");

            // Store entered email
            input = scanner.nextLine();

            // Check email format
            error = validation.checkEmail(input);

            // Check if email contains error
            if (!error.isEmpty()) {
                // Display email error message
                System.out.println(error);
            }

        } while (!error.isEmpty());

        // Loop until user inputs valid date
        do {
            // Request user to input date
            System.out.print("Date: ");

            // Store entered date
            input = scanner.nextLine();

            // Check date format
            error = validation.checkDate(input);

            // Check if date contains error
            if (!error.isEmpty()) {
                // Display date error message
                System.out.println(error);
            }

        } while (!error.isEmpty());
    }
}
