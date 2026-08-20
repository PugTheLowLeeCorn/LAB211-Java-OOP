package s16;

/**
 * S16 - Shopping program.
 *
 * Calculates the total value of bills and checks whether the wallet has enough
 * money.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class S16 {

    /**
     * Starts the shopping program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Create validation for console input.
        Validation validation = new Validation();

        // Create the object responsible for running the shopping program.
        ShoppingProgram program = new ShoppingProgram(validation);

        // Start the shopping program.
        program.run();
    }
}
