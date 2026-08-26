package l02;

import java.util.Scanner;

/**
 * L02 - Utility class for input validation and reading data from keyboard.
 *
 * @author Nguyễn Đăng Khoa CE170420
 * @since 15/08/2026
 */
public class Validation {

    // Creates one Scanner object to read input from the keyboard.
    private static final Scanner sc = new Scanner(System.in);
    private static final FileManager fileManager = new FileManager();

    /**
     * Reads a string from keyboard.
     *
     * @param message prompt message
     * @return trimmed input
     */
    public static String getString(String message) {
        // Displays the input message.
        System.out.print(message);

        try {
            // Reads the user's input and removes spaces at both ends.
            return sc.nextLine().trim();
        } catch (Exception e) {
            // Displays an error if the input cannot be read.
            System.out.println("Error reading input. Please try again.");

            // Records the input error in the test file.
            fileManager.logTest("FAIL - Error reading input.");

            // Returns an empty string when an error occurs.
            return "";
        }
    }

    /**
     * Reads a non-empty string.
     *
     * @param message prompt message
     * @return non-empty string
     */
    public static String getNonEmptyString(String message) {
        // Repeats until the user enters a valid value.
        while (true) {

            // Reads the user's input.
            String input = getString(message);

            // Checks that the input is not null and not empty.
            if (input != null && !input.isEmpty()) {
                return input;
            }

            // Displays an error for empty input.
            String error = "Input cannot be empty. Please try again.";
            System.out.println(error);

            // Records the invalid input in the test file.
            fileManager.logTest("FAIL - " + error);
        }
    }

    /**
     * Reads and validates Student ID. ID must start with two letters and
     * contain only letters and numbers.
     *
     * @param message prompt message
     * @return valid Student ID
     */
    public static String getStudentId(String message) {
        // Repeats until a valid Student ID is entered.
        while (true) {

            // Reads a non-empty Student ID.
            String id = getNonEmptyString(message);

            // Checks whether ID starts with 2 letters
            // and the remaining characters are letters or numbers.
            if (id.matches("^[A-Za-z]{2}[A-Za-z0-9]*$")) {

                // Records the valid Student ID.
                fileManager.logTest("Input Student ID: " + id);

                // Returns the valid Student ID.
                return id;
            }

            // Error message for an invalid Student ID.
            String error = "Student ID must start with 2 letters and contain only letters and numbers.";
            System.out.println(error);

            // Records the invalid Student ID.
            fileManager.logTest("Input Student ID: " + id);

            // Records the validation error.
            fileManager.logTest("FAIL - " + error);
        }
    }

    /**
     * Reads and validates Student Name. Name can contain letters and spaces
     * only.
     *
     * @param message prompt message
     * @return valid student name
     */
    public static String getStudentName(String message) {
        // Repeats until a valid student name is entered.
        while (true) {

            // Reads a non-empty student name.
            String name = getNonEmptyString(message);

            // Checks that the name contains only letters and spaces.
            if (name.matches("^[A-Za-z ]+$")) {

                // Records the valid student name.
                fileManager.logTest("Input Student Name: " + name);

                // Returns the valid student name.
                return name;
            }

            // Error message for an invalid name.
            String error = "Student name must contain only letters and spaces.";
            System.out.println(error);

            // Records the invalid student name.
            fileManager.logTest("Input Student Name: " + name);

            // Records the validation error.
            fileManager.logTest("FAIL - " + error);
        }
    }

    /**
     * Reads and validates Semester. Semester can contain letters and numbers
     * only.
     *
     * @param message prompt message
     * @return valid semester
     */
    public static String getSemester(String message) {
        // Repeats until a valid semester is entered.
        while (true) {

            // Reads a non-empty semester.
            String semester = getNonEmptyString(message);

            // Checks that semester contains only letters and numbers.
            if (semester.matches("^[A-Za-z0-9]+$")) {

                // Records the valid semester.
                fileManager.logTest("Input Semester: " + semester);

                // Returns the valid semester.
                return semester;
            }

            // Error message for an invalid semester.
            String error = "Semester must contain only letters and numbers.";
            System.out.println(error);

            // Records the invalid semester.
            fileManager.logTest("Input Semester: " + semester);

            // Records the validation error.
            fileManager.logTest("FAIL - " + error);
        }
    }

    /**
     * Reads Yes/No choice.
     *
     * @param message prompt message
     * @return Y or N
     */
    public static String getYesNo(String message) {
        // Repeats until the user enters Y or N.
        while (true) {

            // Reads the input and converts it to uppercase.
            String input = getString(message).toUpperCase();

            // Checks whether the input is Y or N.
            if (input.equals("Y") || input.equals("N")) {
                return input;
            }

            // Displays an error for an invalid choice.
            String error = "Please enter Y or N.";
            System.out.println(error);

            // Records the validation error.
            fileManager.logTest("FAIL - " + error);
        }
    }

    /**
     * Reads Update/Delete choice.
     *
     * @param message prompt message
     * @return U or D
     */
    public static String getUpdateOrDelete(String message) {
        // Repeats until the user enters U or D.
        while (true) {

            // Reads the input and converts it to uppercase.
            String input = getString(message).toUpperCase();

            // Checks whether the input is U or D.
            if (input.equals("U") || input.equals("D")) {
                return input;
            }

            // Displays an error for an invalid choice.
            String error = "Please enter U (Update) or D (Delete).";
            System.out.println(error);

            // Records the validation error.
            fileManager.logTest("FAIL - " + error);
        }
    }

    /**
     * Lets the user choose a course.
     *
     * @return selected course
     */
    public static String getCourseName() {
        // Repeats until the user chooses a valid course.
        while (true) {

            // Displays the available courses.
            System.out.println("Course Name options: 1.Java  2..Net  3.C/C++");

            // Reads the course choice.
            String choice = getString("Choose course (1/2/3): ");

            // Checks the selected course.
            switch (choice) {

                // Selects Java.
                case "1":
                    fileManager.logTest("Input Course: Java");
                    return "Java";

                // Selects .Net.
                case "2":
                    fileManager.logTest("Input Course: .Net");
                    return ".Net";

                // Selects C/C++.
                case "3":
                    fileManager.logTest("Input Course: C/C++");
                    return "C/C++";

                // Handles an invalid course choice.
                default:
                    String error = "Invalid choice. Please choose 1, 2 or 3.";
                    System.out.println(error);
                    fileManager.logTest("FAIL - " + error);
            }
        }
    }

    /**
     * Reads a menu choice within a range.
     *
     * @param min minimum value
     * @param max maximum value
     * @return valid choice
     */
    public static int getChoice(int min, int max) {
        // Repeats until the user enters a valid number.
        while (true) {
            try {

                // Reads the user's menu choice as a string.
                String input = getString("Please choose: ");

                // Converts the string to an integer.
                int choice = Integer.parseInt(input);

                // Checks whether the choice is inside the allowed range.
                if (choice >= min && choice <= max) {
                    return choice;
                }

                // Displays an error when the number is outside the range.
                String error = "Choice must be between " + min + " and " + max;
                System.out.println(error);

                // Records the invalid choice.
                fileManager.logTest("FAIL - " + error);

            } catch (NumberFormatException e) {

                // Handles input that is not a valid number.
                String error = "Invalid number. Please enter a number.";
                System.out.println(error);

                // Records the invalid number.
                fileManager.logTest("FAIL - " + error);

            } catch (Exception e) {

                // Handles other unexpected errors.
                String error = "Unexpected error. Please try again.";
                System.out.println(error);

                // Records the unexpected error.
                fileManager.logTest("FAIL - " + error);
            }
        }
    }
}
