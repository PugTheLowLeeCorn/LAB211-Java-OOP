package v02;

/**
 * Program to manage student marks, classification, and type statistics.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class V02 {

    /**
     * Main method starts the student management program.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Create the program manager and start the program
        StudentManagement management = new StudentManagement(new Validation());
        management.run();
    }
}
