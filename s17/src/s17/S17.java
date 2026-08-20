package s17;

/**
 * S17 - Person Management.
 *
 * Manages person information and sorts persons by salary.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class S17 {

    /**
     * Starts the person management program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Create validation for console input.
        Validation validation = new Validation();

        // Create the person management object.
        PersonManagement management
                = new PersonManagement(validation);

        // Start the person management program.
        management.run();
    }
}
