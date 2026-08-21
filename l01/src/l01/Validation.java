package l01;

import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Provides input and validation methods for the program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class Validation {

    // Reads input directly from the console.
    private final Scanner consoleScanner;

    /**
     * Creates validation object using console input.
     */
    public Validation() {
        // Create scanner for console input.
        consoleScanner = new Scanner(System.in);
    }

    /**
     * Reads the next input from the console.
     *
     * @return next input line
     */
    private String readLine() {
        return consoleScanner.nextLine();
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
            System.out.print(message);

            String input = readLine().trim();

            // Reject empty input.
            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty.");
        }
    }

    /**
     * Inputs a unique positive candidate ID.
     *
     * @param message input message
     * @param candidates list of existing candidates
     * @return unique candidate ID
     */
    public int inputUniqueCandidateId(
            String message, ArrayList<Candidate> candidates) {

        // Keep asking until a unique positive ID is entered.
        while (true) {
            int candidateId = inputIntInRange(
                    message, 1, Integer.MAX_VALUE);

            // Check whether the candidate ID already exists.
            if (!isCandidateIdExists(
                    candidateId, candidates)) {
                return candidateId;
            }

            System.out.println(
                    "Candidate ID already exists.");
        }
    }

    /**
     * Checks whether a candidate ID already exists.
     *
     * @param candidateId candidate ID to check
     * @param candidates list of existing candidates
     * @return true if candidate ID exists
     */
    private boolean isCandidateIdExists(
            int candidateId,
            ArrayList<Candidate> candidates) {

        // Check every existing candidate.
        for (Candidate candidate : candidates) {

            // Compare the current candidate ID.
            if (candidate.getCandidateId() == candidateId) {
                return true;
            }
        }

        return false;
    }

    /**
     * Inputs a valid candidate name.
     *
     * @param message input message
     * @return valid candidate name
     */
    public String inputName(String message) {
        // Keep asking until a valid name is entered.
        while (true) {
            String name = inputString(message);

            // Check whether the name contains only letters and spaces.
            if (isText(name)) {
                return name;
            }

            System.out.println(
                    "Input must contain only letters and spaces.");
        }
    }

    /**
     * Inputs a valid candidate name for searching.
     *
     * @param message input message
     * @return valid search name
     */
    public String inputSearchName(String message) {
        // Keep asking until a valid search name is entered.
        while (true) {
            String name = inputString(message);

            // Check whether the search name contains only letters and spaces.
            if (isText(name)) {
                return name;
            }

            System.out.println(
                    "Candidate name must contain only letters and spaces.");
        }
    }

    /**
     * Inputs text containing only letters and spaces.
     *
     * @param message input message
     * @return valid text
     */
    public String inputText(String message) {
        // Keep asking until valid text is entered.
        while (true) {
            String input = inputString(message);

            // Check whether the input contains only letters and spaces.
            if (isText(input)) {
                return input;
            }

            System.out.println(
                    "Input must contain only letters and spaces.");
        }
    }

    /**
     * Checks whether text contains only letters and spaces.
     *
     * @param input text to check
     * @return true if the text is valid
     */
    private boolean isText(String input) {
        boolean hasLetter = false;

        // Check every character in the input.
        for (int i = 0; i < input.length(); i++) {
            char character = input.charAt(i);

            // Accept letters in the text.
            if (Character.isLetter(character)) {
                hasLetter = true;
            } else if (character != ' ') {
                // Reject numbers and special characters.
                return false;
            }
        }

        // Require at least one letter.
        return hasLetter;
    }

    /**
     * Inputs a valid integer number.
     *
     * @param message input message
     * @return valid integer
     */
    public int inputInt(String message) {
        // Keep asking until a valid integer is entered.
        while (true) {
            System.out.print(message);

            try {
                // Convert input to integer.
                return Integer.parseInt(
                        readLine().trim());

            } catch (NumberFormatException e) {
                // Handle invalid integer input.
                System.out.println(
                        "Please input an integer number.");
            }
        }
    }

    /**
     * Inputs an integer in a given range.
     *
     * @param message input message
     * @param min minimum value
     * @param max maximum value
     * @return valid integer
     */
    public int inputIntInRange(
            String message,
            int min,
            int max) {

        // Keep asking until the value is valid.
        while (true) {
            int value = inputInt(message);

            // Check value in the required range.
            if (value >= min && value <= max) {
                return value;
            }

            System.out.println(
                    "Please input value from "
                    + min + " to " + max + ".");
        }
    }

    /**
     * Inputs a valid candidate birth year.
     *
     * @param message input message
     * @return valid birth year
     */
    public int inputBirthYear(String message) {
        // Get current year.
        int currentYear = Year.now().getValue();

        // Birth year must be from 1900 to current year.
        return inputIntInRange(
                message,
                1900,
                currentYear);
    }

    /**
     * Inputs a valid phone number.
     *
     * @param message input message
     * @return valid phone number
     */
    public String inputPhone(String message) {
        // Keep asking until a valid phone number is entered.
        while (true) {
            System.out.print(message);

            String phone = readLine().trim();

            // Phone must start with 0 and contain 10 or 11 digits.
            // An optional extension can contain up to 3 digits.
            if (phone.matches("0[0-9]{9,10}(-[0-9]{3})?")) {
                return phone;
            }

            System.out.println("Phone must contain 10 or 11 digits and optional extension.");
        }
    }

    /**
     * Inputs a valid email.
     *
     * @param message input message
     * @return valid email
     */
    public String inputEmail(String message) {
        while (true) {
            System.out.print(message);

            String email = readLine().trim();

            // Check the required email format.
            if (email.matches(
                    "[A-Za-z0-9]+@[A-Za-z0-9]+(?:\\.[A-Za-z0-9]+){1,2}")) {
                return email;
            }

            System.out.println("Please input email in correct format.");
        }
    }

    /**
     * Inputs a valid graduation date in DD/MM/YYYY format.
     *
     * @param message input message
     * @return valid graduation date
     */
    public String inputGraduationDate(String message) {
        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);

        // Keep asking until a valid date is entered.
        while (true) {
            String date = inputString(message);

            try {
                // Check date format and date validity.
                LocalDate.parse(date, formatter);
                return date;

            } catch (DateTimeParseException e) {
                System.out.println(
                        "Please input date in dd/MM/yyyy format.");
            }
        }
    }

    /**
     * Inputs a valid graduation rank.
     *
     * @param message input message
     * @return valid graduation rank
     */
    public String inputGraduationRank(String message) {
        // Keep asking until a valid rank is entered.
        while (true) {
            System.out.print(message);

            String rank = readLine().trim();

            if (rank.equalsIgnoreCase("Excellence")) {
                return "Excellence";
            }

            if (rank.equalsIgnoreCase("Good")) {
                return "Good";
            }

            if (rank.equalsIgnoreCase("Fair")) {
                return "Fair";
            }

            if (rank.equalsIgnoreCase("Poor")) {
                return "Poor";
            }

            System.out.println(
                    "Rank must be Excellence, Good, Fair or Poor.");
        }
    }

    /**
     * Inputs a Y or N choice.
     *
     * @param message input message
     * @return true for Y, false for N
     */
    public boolean inputYesNo(String message) {
        // Keep asking until Y or N is entered.
        while (true) {
            System.out.print(message);

            String choice = readLine().trim();

            if (choice.equalsIgnoreCase("Y")) {
                return true;
            }

            if (choice.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println(
                    "Please input Y or N.");
        }
    }

    /**
     * Checks whether a string contains only digits.
     *
     * @param input string to check
     * @return true if all characters are digits
     */
    private boolean isDigits(String input) {
        // Reject an empty string.
        if (input.isEmpty()) {
            return false;
        }

        // Check every character in the input.
        for (int i = 0; i < input.length(); i++) {

            // Reject a non-digit character.
            if (!Character.isDigit(input.charAt(i))) {
                return false;
            }
        }

        // All characters are digits.
        return true;
    }
}
