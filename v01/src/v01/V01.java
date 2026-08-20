package v01;

/**
 * Program to change number between binary, decimal, and hexadecimal.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 18/08/2026
 */
public class V01 {

    /**
     * Main method starts the number conversion program.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Create the program manager and start the program
        BaseNumber baseNumber = new BaseNumber(new Validation());
        baseNumber.run();
    }
}
