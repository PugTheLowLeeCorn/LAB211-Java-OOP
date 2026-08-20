package l01;

/**
 * Program to manage Candidates of company.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class L01 {

    /**
     * Starts the candidate management program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Create validation for console input.
        Validation validation = new Validation();

        // Create the object responsible for managing candidates.
        CandidateManagement management = new CandidateManagement(validation);

        // Start the candidate management program.
        management.run();
    }
}