package s03;

/**
 * S03 - Insert New Element.
 *
 * Inserts a new element into a sorted array.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class S03 {

    /**
     * Main method starts the array insertion program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Create validation for console input.
        Validation validation = new Validation();

        // Create the object responsible for array operations.
        ArrayInsertion insertion = new ArrayInsertion(validation);

        // Start the array insertion program.
        insertion.run();
    }
}
