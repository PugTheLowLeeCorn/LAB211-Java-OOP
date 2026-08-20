package v02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Manages student input, average calculation, classification, and statistics.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class StudentManagement {

    // Store all Student objects entered by the user
    private final List<Student> students;

    // Handle user input and validation for this manager
    private final Validation validation;

    /**
     * Creates a student management object.
     *
     * @param validation validation object used for user input
     */
    public StudentManagement(Validation validation) {
        // Create an empty list to store students during the program
        students = new ArrayList<>();

        // Store the Validation object received from the caller
        this.validation = validation;
    }

    /**
     * Runs the student management program.
     */
    public void run() {
        System.out.println(
                "====== Management Student Program ======");

        // Input all students before calculating their average and type
        inputStudents();

        // Calculate average and classification for all entered students
        averageStudent(students);

        // Display all students after classification is completed
        displayStudents(students);

        // Calculate percentage statistics for all student types
        HashMap<String, Double> percentages
                = getPercentTypeStudent(students);

        // Display the final classification statistics
        displayStatistics(percentages);
    }

    /**
     * Inputs student information until the user chooses to stop.
     */
    public void inputStudents() {
        String choice;

        // At least one student must be entered before asking to continue
        do {
            // Input basic student information
            String name = validation.inputString("Name: ");
            String classes = validation.inputString("Classes: ");

            // Input and validate three subject marks from 0 to 10
            double maths = validation.inputMark("Maths");
            double chemistry = validation.inputMark("Chemistry");
            double physics = validation.inputMark("Physics");

            // Create a Student object and save it to the list
            students.add(createStudent(name, classes, maths, chemistry, physics));

            // Ask whether another Student object should be entered
            choice = validation.inputYesNo("Do you want to enter more student information?(Y/N): ");
        } while (choice.equalsIgnoreCase("Y"));
    }

    /**
     * Creates a Student object from input information.
     *
     * @param name student name
     * @param classes student class
     * @param maths mathematics mark
     * @param chemistry chemistry mark
     * @param physics physics mark
     * @return created Student object
     */
    public Student createStudent(String name, String classes,
            double maths, double chemistry, double physics) {
        // Pass all received information to the Student constructor
        return new Student(name, classes, maths, chemistry, physics);
    }

    /**
     * Calculates average mark and classifies every student in the list.
     *
     * @param students list of students not classified yet
     * @return list of students with average and type already calculated
     */
    public List<Student> averageStudent(List<Student> students) {
        // Process each Student object stored in the list
        for (Student student : students) {
            // Calculate average of Mathematics, Chemistry, and Physics
            double average = (student.getMaths()
                    + student.getChemistry()
                    + student.getPhysics()) / 3;

            // Save calculated average back into the current Student object
            student.setAverage(average);

            // Classify student from the highest range to the lowest range
            if (average > 7.5) {
                student.setType("A");
            } else if (average >= 6) {
                student.setType("B");
            } else if (average >= 4) {
                student.setType("C");
            } else {
                student.setType("D");
            }
        }

        // Return the same list after all students have been classified
        return students;
    }

    /**
     * Calculates the percentage of students in each classification type.
     *
     * @param students list of students already classified
     * @return percentages stored with keys A, B, C, and D
     */
    public HashMap<String, Double> getPercentTypeStudent(
            List<Student> students) {

        // Store each classification type together with its percentage
        HashMap<String, Double> percentages = new HashMap<>();

        // Counters record the number of students in each type
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;

        // Count the number of students in each classification type
        for (Student student : students) {
            // Increase the counter that matches the student's type
            switch (student.getType()) {
                case "A":
                    countA++;
                    break;

                case "B":
                    countB++;
                    break;

                case "C":
                    countC++;
                    break;

                case "D":
                    countD++;
                    break;
            }
        }

        // Avoid division by zero if the list does not contain any student
        if (students.isEmpty()) {
            percentages.put("A", 0.0);
            percentages.put("B", 0.0);
            percentages.put("C", 0.0);
            percentages.put("D", 0.0);
            return percentages;
        }

        // Use total number of students as denominator for percentage
        double total = students.size();

        // Calculate and store percentage of each classification type
        percentages.put("A", countA * 100.0 / total);
        percentages.put("B", countB * 100.0 / total);
        percentages.put("C", countC * 100.0 / total);
        percentages.put("D", countD * 100.0 / total);

        // Return the map containing all classification percentages
        return percentages;
    }

    /**
     * Displays all classified students.
     *
     * @param students list of classified students
     */
    public void displayStudents(List<Student> students) {
        // Traverse the list and display one Student object at a time
        for (int i = 0; i < students.size(); i++) {
            // Get the current Student object by its list index
            Student student = students.get(i);

            System.out.println(
                    "------ Student" + (i + 1) + " Info ------");
            //Display student name
            System.out.println(
                    "Name: " + student.getName());
            //Display student classes
            System.out.println(
                    "Classes: " + student.getClasses());
            // Display average point
            System.out.printf(
                    "AVG: %.2f%n", student.getAverage());
            //Display student type
            System.out.println(
                    "Type: " + student.getType());
        }
    }

    /**
     * Displays percentage statistics for each student type.
     *
     * @param percentages percentage map with keys A, B, C, and D
     */
    public void displayStatistics(
            HashMap<String, Double> percentages) {

        System.out.println(
                "--------Classification Info -----");

        // Retrieve and display each percentage 
        System.out.printf(
                "A: %.2f%%%n", percentages.get("A"));
        System.out.printf(
                "B: %.2f%%%n", percentages.get("B"));
        System.out.printf(
                "C: %.2f%%%n", percentages.get("C"));
        System.out.printf(
                "D: %.2f%%%n", percentages.get("D"));
    }
}
