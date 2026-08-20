package v01;

/**
 * Manages number input, conversion, and output between different bases.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 18/08/2026
 */
public class BaseNumber {

    // Handle user input and validation
    private final Validation validation;

    /**
     * Creates a number conversion object.
     *
     * @param validation validation object used for user input
     */
    public BaseNumber(Validation validation) {
        // Store the Validation object received from the caller
        this.validation = validation;
    }

    /**
     * Runs the number conversion program.
     */
    public void run() {
        System.out.println(
                "====== Change Base Number System ======");

        String choice;

        do {
            // Input the base of the original number
            int inputBase = validation.inputBase("Input base");

            // Input the base of the converted number
            int outputBase = validation.inputBase("Output base");

            // Input and validate the number
            String inputValue = validation.inputNumber(
                    "Input value: ", inputBase);

            // Convert the input number to the output base
            String outputValue = convertBase(
                    inputValue, inputBase, outputBase);

            // Display the converted result
            System.out.println("Output value: " + outputValue);

            // Ask whether the user wants to continue
            choice = validation.inputYesNo(
                    "Do you want to continue?(Y/N): ");

        } while (choice.equalsIgnoreCase("Y"));
    }

    /**
     * Converts a number from one base to another base.
     *
     * @param inputValue input number
     * @param inputBase input base
     * @param outputBase output base
     * @return converted number
     */
    public String convertBase(
            String inputValue, int inputBase, int outputBase) {

        // Convert the input number to decimal
        long decimalValue = toDecimal(inputValue, inputBase);

        // Convert decimal number to the required base
        return fromDecimal(decimalValue, outputBase);
    }

    /**
     * Converts a number from binary or hexadecimal to decimal.
     *
     * Formula: result = result * base + digit.
     *
     * @param inputValue input number
     * @param inputBase input base
     * @return decimal value
     */
    public long toDecimal(String inputValue, int inputBase) {
        long result = 0;

        // Process each digit from left to right
        for (int i = 0; i < inputValue.length(); i++) {
            int digit = getDigitValue(inputValue.charAt(i));

            // Shift previous digits to the next position
            result = result * inputBase + digit;
        }

        return result;
    }

    /**
     * Converts a decimal number to binary or hexadecimal.
     *
     * Formula: repeatedly divide by base and store the remainders.
     *
     * @param decimalValue decimal value
     * @param outputBase output base
     * @return converted number
     */
    public String fromDecimal(long decimalValue, int outputBase) {
        if (decimalValue == 0) {
            return "0";
        }

        String result = "";

        // Repeatedly divide the number by the output base
        while (decimalValue > 0) {
            long remainder = decimalValue % outputBase;

            // Convert remainder to the corresponding character
            result = getDigitCharacter((int) remainder) + result;

            // Continue with the quotient
            decimalValue /= outputBase;
        }

        return result;
    }

    /**
     * Converts a character digit to its numeric value.
     *
     * @param character digit character
     * @return numeric value of the digit
     */
    private int getDigitValue(char character) {
        // Convert decimal digits
        if (character >= '0' && character <= '9') {
            return character - '0';
        }

        // Convert hexadecimal letters
        return character - 'A' + 10;
    }

    /**
     * Converts a numeric digit to a character.
     *
     * @param digit numeric digit
     * @return character representation of the digit
     */
    private char getDigitCharacter(int digit) {
        // Return decimal digit character
        if (digit < 10) {
            return (char) ('0' + digit);
        }

        // Return hexadecimal letter
        return (char) ('A' + digit - 10);
    }
}
