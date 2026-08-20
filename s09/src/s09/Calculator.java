package s09;

/**
 * Provides calculation methods for normal calculator and BMI calculator.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 12/08/2026
 */
public class Calculator {

    /**
     * Calculates two numbers using the selected operator.
     *
     * @param a first number
     * @param operator selected operator
     * @param b second number
     * @return calculation result
     */
    public double calculate(double a, Operator operator, double b) {
        // Perform calculation according to selected operator
        switch (operator) {
            case ADD:
                return a + b;

            case SUBTRACT:
                return a - b;

            case MULTIPLY:
                return a * b;

            case DIVIDE:
                return a / b;

            case POWER:
                // Calculate a to the power of b
                return Math.pow(a, b);

            case EQUAL:
                // Keep current memory value when equal is selected
                return a;

            default:
                // Keep current value if no operator matches
                return a;
        }
    }

    /**
     * Calculates BMI status from weight and height.
     *
     * @param weight weight in kilograms
     * @param height height in centimeters
     * @return BMI status
     */
    public BMI calculateBMI(double weight, double height) {
        // Calculate BMI number before classifying BMI status
        double bmi = getBMIValue(weight, height);

        // Classify BMI from the lowest range to the highest range
        if (bmi < 19) {
            return BMI.UNDER_STANDARD;
        }

        if (bmi < 25) {
            return BMI.STANDARD;
        }

        if (bmi < 30) {
            return BMI.OVERWEIGHT;
        }

        if (bmi < 40) {
            return BMI.FAT;
        }

        return BMI.VERY_FAT;
    }

    /**
     * Calculates BMI number from weight and height.
     *
     * @param weight weight in kilograms
     * @param height height in centimeters
     * @return BMI number
     */
    public double getBMIValue(double weight, double height) {
        // Convert height from centimeters to meters
        double heightMeter = height / 100;

        // Calculate and return BMI number
        return weight / Math.pow(heightMeter, 2);
    }
}
