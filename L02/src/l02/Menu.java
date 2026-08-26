package l02;

/**
 * L02 - Handles displaying the menu and controlling program flow.
 *
 * @author Nguyễn Đăng Khoa CE170420
 * @since 15/08/2026
 */
public class Menu {

    // Stores the StudentManager object used to perform student functions.
    private StudentManager manager;
    private FileManager fileManager;

    /**
     * Creates a Menu object.
     *
     * @param manager student manager used to handle student operations
     */
    public Menu(StudentManager manager) {
        // Assigns the manager object to the class variable.
        this.manager = manager;
        this.fileManager = new FileManager();
    }

    /**
     * Displays the main menu.
     */
    public void showMenu() {
        // Displays the program title.
        System.out.println("\nWELCOME TO STUDENT MANAGEMENT");
        // Displays the Create option.
        System.out.println("1. Create");
        // Displays the Find and Sort option.
        System.out.println("2. Find and Sort");
        // Displays the Update/Delete option.
        System.out.println("3. Update/Delete");
        // Displays the Report option.
        System.out.println("4. Report");
        // Displays the Exit option.
        System.out.println("5. Exit");
    }

    /**
     * Runs the main menu until the user chooses Exit.
     */
    public void run() {
        // Stores the user's menu choice.
        int choice = 0;
        // Repeats the menu until the user chooses option 5.
        do {
            try {
                // Displays the main menu.
                showMenu();
                // Gets a valid menu choice from 1 to 5.
                choice = Validation.getChoice(1, 5);
                // Performs an operation based on the user's choice.
                switch (choice) {
                    // Create a new student.
                    case 1:
                        manager.createStudent();
                        break;
                    // Find students by name and sort the result.
                    case 2:
                        manager.findAndSort();
                        break;
                    // Update or delete a student.
                    case 3:
                        manager.updateOrDelete();
                        break;
                    // Display the student report.
                    case 4:
                        manager.report();
                        break;
                    // Exit the program.
                    case 5:
                        System.out.println("Exiting program. Goodbye!");
                        fileManager.logTest("PASS - Program exited.");
                        break;
                }
            } catch (Exception e) {
                // Displays the error message when an unexpected error occurs.
                System.out.println(
                        "An unexpected error occurred: " + e.getMessage()
                );
                // Asks the user to try again.
                System.out.println("Please try again.");
                // Records the error in the test result file.
                fileManager.logTest("FAIL - Unexpected error: " + e.getMessage());
                // Resets the choice so the menu continues running.
                choice = 0;
            }
            // Continues displaying the menu until choice is 5.
        } while (choice != 5);
    }
}
