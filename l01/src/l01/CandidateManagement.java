package l01;

import java.util.ArrayList;

/**
 * Manages creating, displaying and searching candidates.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class CandidateManagement {

    // Stores all candidates loaded from and added to the data file.
    private final ArrayList<Candidate> candidates;

    // Provides methods for validating user input.
    private final Validation validation;

    // Handles reading and writing candidate data.
    private final DataFile dataFile;

    /**
     * Creates candidate management with console input.
     */
    public CandidateManagement() {
        candidates = new ArrayList<>();
        validation = new Validation();
        dataFile = new DataFile("data.txt");
    }

    /**
     * Creates candidate management with the given validation object.
     *
     * @param validation validation object
     */
    public CandidateManagement(Validation validation) {
        candidates = new ArrayList<>();
        this.validation = validation;
        dataFile = new DataFile("data.txt");
    }

    /**
     * Runs the candidate management menu.
     */
    public void run() {
        // Load existing candidates before showing the menu.
        candidates.addAll(dataFile.readCandidates());

        // Display candidates already stored in the data file.
        displayCandidates();

        // Keep displaying the menu until the user chooses Exit.
        while (true) {
            // Display all available options.
            displayMenu();

            // Get a valid menu choice from 1 to 5.
            int choice = validation.inputIntInRange(
                    "Please choose: ", 1, 5);

            // Execute the function based on the selected option.
            switch (choice) {
                case 1:
                    // Create an Experience candidate.
                    createExperience();
                    break;

                case 2:
                    // Create a Fresher candidate.
                    createFresher();
                    break;

                case 3:
                    // Create an Intern candidate.
                    createIntern();
                    break;

                case 4:
                    // Search candidates by name and type.
                    searchCandidate();
                    break;

                case 5:
                    // Save all candidates before exiting.
                    dataFile.writeCandidates(candidates);

                    // Stop the program.
                    System.out.println("Program exited. Thank you for using our program.");
                    return;
            }
        }
    }

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
        // Display the title of the program.
        System.out.println("CANDIDATE MANAGEMENT SYSTEM");

        // Display the functions available to the user.
        System.out.println("1. Experience");
        System.out.println("2. Fresher");
        System.out.println("3. Internship");
        System.out.println("4. Searching");
        System.out.println("5. Exit");
    }

    /**
     * Creates and stores an experience candidate.
     */
    private void createExperience() {
        // Allow the user to create multiple Experience candidates.
        while (true) {
            // Display the creation heading.
            System.out.println(
                    "----- CREATE EXPERIENCE CANDIDATE -----");

            // Input common candidate information.
            int candidateId = validation.inputUniqueCandidateId(
                    "Candidate ID: ", candidates);

            String firstName = validation.inputName(
                    "First Name: ");

            String lastName = validation.inputName(
                    "Last Name: ");

            int birthDate = validation.inputBirthYear(
                    "Birth Date: ");

            String address = validation.inputString(
                    "Address: ");

            String phone = validation.inputPhone(
                    "Phone: ");

            String email = validation.inputEmail(
                    "Email: ");

            // Input information specific to Experience candidates.
            int expInYear = validation.inputIntInRange(
                    "Year of Experience: ", 0, 100);

            String proSkill = validation.inputString(
                    "Professional Skill: ");

            // Create an Experience object.
            Experience experience = new Experience(
                    candidateId,
                    firstName,
                    lastName,
                    birthDate,
                    address,
                    phone,
                    email,
                    0,
                    expInYear,
                    proSkill);

            // Add the candidate to the common list.
            candidates.add(experience);

            System.out.println(
                    "Candidate created successfully.");

            // Ask whether the user wants to continue.
            if (!validation.inputYesNo(
                    "Do you want to continue (Y/N): ")) {

                // Display candidates and return to the main menu.
                displayCandidates();
                return;
            }
        }
    }

    /**
     * Creates and stores a fresher candidate.
     */
    private void createFresher() {
        // Allow the user to create multiple Fresher candidates.
        while (true) {
            // Display the creation heading.
            System.out.println(
                    "----- CREATE FRESHER CANDIDATE -----");

            // Input common candidate information.
            int candidateId = validation.inputUniqueCandidateId(
                    "Candidate ID: ", candidates);

            String firstName = validation.inputName(
                    "First Name: ");

            String lastName = validation.inputName(
                    "Last Name: ");

            int birthDate = validation.inputBirthYear(
                    "Birth Date: ");

            String address = validation.inputString(
                    "Address: ");

            String phone = validation.inputPhone(
                    "Phone: ");

            String email = validation.inputEmail(
                    "Email: ");

            // Input information specific to Fresher candidates.
            String graduationDate = validation.inputGraduationDate(
                    "Graduation Date (dd/MM/yyyy): ");

            String graduationRank = validation.inputGraduationRank(
                    "Graduation Rank: ");

            String education = validation.inputText(
                    "Education: ");

            // Create a Fresher object.
            Fresher fresher = new Fresher(
                    candidateId,
                    firstName,
                    lastName,
                    birthDate,
                    address,
                    phone,
                    email,
                    1,
                    graduationDate,
                    graduationRank,
                    education);

            // Add the candidate to the common list.
            candidates.add(fresher);

            System.out.println(
                    "Candidate created successfully.");

            // Ask whether the user wants to continue.
            if (!validation.inputYesNo(
                    "Do you want to continue (Y/N): ")) {

                // Display candidates and return to the main menu.
                displayCandidates();
                return;
            }
        }
    }

    /**
     * Creates and stores an intern candidate.
     */
    private void createIntern() {
        // Allow the user to create multiple Intern candidates.
        while (true) {
            // Display the creation heading.
            System.out.println(
                    "----- CREATE INTERN CANDIDATE -----");

            // Input common candidate information.
            int candidateId = validation.inputUniqueCandidateId(
                    "Candidate ID: ", candidates);

            String firstName = validation.inputName(
                    "First Name: ");

            String lastName = validation.inputName(
                    "Last Name: ");

            int birthDate = validation.inputBirthYear(
                    "Birth Date: ");

            String address = validation.inputString(
                    "Address: ");

            String phone = validation.inputPhone(
                    "Phone: ");

            String email = validation.inputEmail(
                    "Email: ");

            // Input information specific to Intern candidates.
            String majors = validation.inputText(
                    "Majors: ");

            String semester = validation.inputString(
                    "Semester: ");

            String universityName = validation.inputText(
                    "University Name: ");

            // Create an Intern object.
            Intern intern = new Intern(
                    candidateId,
                    firstName,
                    lastName,
                    birthDate,
                    address,
                    phone,
                    email,
                    2,
                    majors,
                    semester,
                    universityName);

            // Add the candidate to the common list.
            candidates.add(intern);

            System.out.println(
                    "Candidate created successfully.");

            // Ask whether the user wants to continue.
            if (!validation.inputYesNo(
                    "Do you want to continue (Y/N): ")) {

                // Display candidates and return to the main menu.
                displayCandidates();
                return;
            }
        }
    }

    /**
     * Displays candidates grouped by candidate type.
     */
    private void displayCandidates() {
        // Display the heading of the candidate list.
        System.out.println("List of candidate:");

        // Display all Experience candidates.
        displayCandidatesByType(
                0,
                "===========EXPERIENCE CANDIDATE============");

        // Display all Fresher candidates.
        displayCandidatesByType(
                1,
                "=============FRESHER CANDIDATE=============");

        // Display all Intern candidates.
        displayCandidatesByType(
                2,
                "==============INTERN CANDIDATE=============");
    }

    /**
     * Displays candidate names of a given type.
     *
     * @param type candidate type
     * @param title candidate group title
     */
    private void displayCandidatesByType(
            int type, String title) {

        // Display the title of the current candidate group.
        System.out.println(title);

        // Check every candidate in the list.
        for (Candidate candidate : candidates) {

            // Display the candidate when the type is matched.
            if (candidate.getCandidateType() == type) {
                System.out.println(candidate.getFullName());
            }
        }
    }

    /**
     * Searches candidates by name and candidate type.
     */
    private void searchCandidate() {
        // Stop searching when there are no candidates.
        if (candidates.isEmpty()) {
            System.out.println("No candidate available.");
            return;
        }

        // Show the current candidate list before searching.
        displayCandidates();

        // Input the name or part of the name to search.
        String name = validation.inputSearchName(
                "Input Candidate name (First name or Last name): ");

        // Input the candidate type to search.
        int type = validation.inputIntInRange(
                "Input type of candidate: ", 0, 2);

        // Display the heading for search results.
        System.out.println("The candidates found:");

        // Display the table header.
        displaySearchHeader();

        // Used to number the candidates found.
        int count = 0;

        // Check all candidates in the list.
        for (Candidate candidate : candidates) {

            // Get the full name of the current candidate.
            String fullName = candidate.getFullName();

            // Check if the name and type match.
            if (fullName.toLowerCase().contains(name.toLowerCase())
                    && candidate.getCandidateType() == type) {

                // Increase the result number.
                count++;

                // Display the matching candidate.
                displaySearchResult(count, candidate);
            }
        }

        // Display the bottom border when candidates are found.
        if (count > 0) {
            displaySearchBottomBorder();
        } else {
            // Display a message when no candidate matches.
            System.out.println("No candidate found.");
        }
    }

    /**
     * Displays the search result table header.
     */
    private void displaySearchHeader() {
        // Display the top border of the table.
        System.out.println(
                "+---+--------------------+---------+------------------+--------------+"
                + "-------------------------+----+");

        // Display the column names.
        System.out.printf(
                "|%-3s|%-20s|%-9s|%-18s|%-14s|%-25s|%-4s|%n",
                "No.",
                "Fullname",
                "Birthdate",
                "Address",
                "Phone",
                "Email",
                "Type");

        // Display the border below the header.
        System.out.println(
                "+---+--------------------+---------+------------------+--------------+"
                + "-------------------------+----+");
    }

    /**
     * Displays one candidate in the search result.
     *
     * @param number candidate order number
     * @param candidate candidate to display
     */
    private void displaySearchResult(
            int number, Candidate candidate) {

        // Display candidate information inside the table.
        System.out.printf(
                "|%-3d|%-20.20s|%-9d|%-18.18s|%-14.14s|%-25.25s|%-4d|%n",
                number,
                candidate.getFullName(),
                candidate.getBirthDate(),
                candidate.getAddress(),
                candidate.getPhone(),
                candidate.getEmail(),
                candidate.getCandidateType());
    }

    /**
     * Displays the bottom border of the search result table.
     */
    private void displaySearchBottomBorder() {
        // Display the bottom border after all search results.
        System.out.println(
                "+---+--------------------+---------+------------------+--------------+"
                + "-------------------------+----+");
    }
}
