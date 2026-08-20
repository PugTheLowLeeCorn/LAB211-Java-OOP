package s09;

/**
 * Controls the menu and program flow of the calculator.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 12/08/2026
 */
public class CalculatorProgram {

    // Validation object handles user input and validation
    private final Validation validation;

    // Calculator object performs normal and BMI calculations
    private final Calculator calculator;

    /**
     * Creates objects used by the calculator program.
     */
    public CalculatorProgram() {
        // Create required objects for program functions
        validation = new Validation();
        calculator = new Calculator();
    }

    /**
     * Runs the main menu and controls the calculator program.
     */
    public void run() {
        // Variable stores user's menu choice
        int choice;

        // Repeat menu until user chooses Exit
        do {
            System.out.println("========= Calculator Program =========");
            System.out.println("1. Normal Calculator");
            System.out.println("2. BMI Calculator");
            System.out.println("3. Exit");

            // Input menu choice from 1 to 3
            choice = validation.inputInRange(
                    "Please choice one option: ", 1, 3);

            // Perform function based on user's choice
            switch (choice) {
                case 1:
                    normalCalculator();
                    break;

                case 2:
                    bmiCalculator();
                    break;

                case 3:
                    System.out.println("Exit program.");
                    break;
            }
        } while (choice != 3);
    }

    /**
     * Performs normal calculator function using temporary memory.
     */
    private void normalCalculator() {
        System.out.println("----- Normal Calculator -----");

        // First entered number becomes the initial memory value
        double memory = validation.inputDouble("Enter number: ");

        // Continue calculating until user enters equal operator
        while (true) {
            // Input operator as a string
            String inputOperator = validation.inputOperator("Enter Operator: ");

            // Convert entered symbol to Operator enum
            Operator operator = validation.checkOperator(inputOperator);

            // Reject unsupported operator and ask again
            if (operator == null) {
                System.out.println("Please input (+, -, *, /, %)");
                continue;
            }

            // Equal operator finishes calculation and displays memory
            if (operator == Operator.EQUAL) {
                System.out.println("Result: " + memory);
                return;
            }

            // Input the next number for calculation
            double number = validation.inputDouble("Enter number: ");

            // Prevent division by zero before calculation
            if (operator == Operator.DIVIDE && number == 0) {
                System.out.println("Cannot divide by zero.");
                continue;
            }

            // Use previous memory as the first number and save new result
            memory = calculator.calculate(memory, operator, number);

            // Display current temporary memory
            System.out.println("Memory: " + memory);
        }
    }

    /**
     * Performs BMI calculator function.
     */
    private void bmiCalculator() {
        System.out.println("----- BMI Calculator -----");

        // Input valid positive weight in kilograms
        double weight = validation.inputBMI("Enter Weight(kg): ");

        // Input valid positive height in centimeters
        double height = validation.inputBMI("Enter Height(cm): ");

        // Calculate BMI number for display
        double bmiValue = calculator.getBMIValue(weight, height);

        // Classify BMI number into a BMI status
        BMI bmiStatus = calculator.calculateBMI(weight, height);

        // Display BMI result with two decimal places
        System.out.printf("BMI Number: %.2f%n", bmiValue);
        System.out.println("BMI Status: " + bmiStatus);
    }
}
