package s17;

/**
 * S17 - Person Management.
 *
 * Manages input, display and sorting of person information.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class PersonManagement {

    // Provides methods for validating console input.
    private final Validation validation;

    /**
     * Creates person management with the given validation object.
     *
     * @param validation validation object
     */
    public PersonManagement(Validation validation) {
        // Store the validation object for later use.
        this.validation = validation;
    }

    /**
     * Runs the person management program.
     */
    public void run() {
        System.out.println(
                "=====Management Person programer=====");

        // Create an array for exactly three persons.
        Person[] persons = new Person[3];

        // Input information for each person.
        for (int i = 0; i < persons.length; i++) {
            System.out.println(
                    "Input Information of Person");

            // Input and validate the person's name.
            String name = validation.inputName(
                    "Please input name:");

            // Input and validate the person's address.
            String address = validation.inputString(
                    "Please input address:");

            // Keep asking for salary until a valid value is entered.
            while (true) {
                String salary = validation.inputLine(
                        "Please input salary:");

                try {
                    // Create a person using the entered information.
                    persons[i] = inputPersonInfo(
                            name, address, salary);

                    // Leave the salary input loop after successful creation.
                    break;

                } catch (Exception e) {
                    // Display the validation error and ask for salary again.
                    System.out.println(e.getMessage());
                }
            }
        }

        try {
            // Sort persons by salary in ascending order.
            persons = sortBySalary(persons);

        } catch (Exception e) {
            // Display the error when the array cannot be sorted.
            System.out.println(e.getMessage());
            return;
        }

        // Display all persons after sorting by salary.
        for (Person person : persons) {
            displayPersonInfo(person);
        }
    }

    /**
     * Creates a person from the given information.
     *
     * @param name name of person
     * @param address address of person
     * @param sSalary salary as a string
     * @return created person
     * @throws Exception if salary is empty, invalid or not positive
     */
    public Person inputPersonInfo(
            String name,
            String address,
            String sSalary) throws Exception {

        // Reject an empty salary before checking its format.
        if (sSalary == null || sSalary.trim().isEmpty()) {
            throw new Exception("You must input Salary.");
        }

        sSalary = sSalary.trim();

        // Count decimal points while checking every salary character.
        int decimalPoint = 0;

        for (int i = 0; i < sSalary.length(); i++) {
            char character = sSalary.charAt(i);

            if (character == '.') {
                decimalPoint++;
            } else if (!Character.isDigit(character)) {
                // Reject letters and special characters in the salary.
                throw new Exception("You must input digit.");
            }
        }

        // Reject invalid decimal formats.
        if (decimalPoint > 1
                || sSalary.equals(".")
                || sSalary.startsWith(".")
                || sSalary.endsWith(".")) {
            throw new Exception("You must input digit.");
        }

        double salary;

        try {
            // Convert the validated salary text to a double value.
            salary = Double.parseDouble(sSalary);

        } catch (NumberFormatException e) {
            // Reject values that cannot be converted to a double.
            throw new Exception("You must input digit.");
        }

        // Salary must be greater than zero.
        if (salary <= 0) {
            throw new Exception(
                    "Salary is greater than zero");
        }

        // Create a person after all information has been validated.
        return new Person(name, address, salary);
    }

    /**
     * Displays one person's information.
     *
     * @param person person to display
     */
    public void displayPersonInfo(Person person) {
        System.out.println(
                "Information of Person you have entered:");

        // Display the person's name.
        System.out.println(
                "Name:" + person.getName());

        // Display the person's address.
        System.out.println(
                "Address:" + person.getAddress());

        // Display the person's salary.
        System.out.println(
                "Salary:" + person.getSalary());

        System.out.println("");
    }

    /**
     * Sorts persons by salary in ascending order.
     *
     * @param person array of persons to sort
     * @return sorted person array
     * @throws Exception if the person array cannot be sorted
     */
    public Person[] sortBySalary(
            Person[] person) throws Exception {

        // Reject a null or empty array before sorting.
        if (person == null || person.length == 0) {
            throw new Exception(
                    "Can't Sort Person");
        }

        // Compare adjacent persons in each pass.
        for (int i = 0; i < person.length - 1; i++) {

            // Compare elements that have not been sorted yet.
            for (int j = 0;
                    j < person.length - i - 1;
                    j++) {

                // Reject null persons before accessing their salary.
                if (person[j] == null
                        || person[j + 1] == null) {
                    throw new Exception(
                            "Can't Sort Person");
                }

                // Swap persons when the left salary is greater.
                if (person[j].getSalary()
                        > person[j + 1].getSalary()) {

                    // Swap the two adjacent persons.
                    Person temp = person[j];
                    person[j] = person[j + 1];
                    person[j + 1] = temp;
                }
            }
        }

        return person;
    }
}
