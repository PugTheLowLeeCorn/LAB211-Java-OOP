/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages student information.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 11/08/2026
 */
public class StudentManager {

    private final List<Student> students;
    private final Validation validation;

    /**
     * Creates StudentManager object.
     *
     * @param validation validation object
     */
    public StudentManager(Validation validation) {
        students = new ArrayList<>();
        this.validation = validation;
    }

    /**
     * Inputs student information.
     */
    public void inputStudentInformation() {
        String choice;

        // Repeat while user wants to enter more students
        do {
            System.out.println("Please input student information");

            // Input and validate student information
            String name = validation.inputName("Name: ");
            String classes = validation.inputString("Classes: ");
            float mark = validation.inputFloat("Mark: ");

            // Add new student to list
            students.add(new Student(name, mark, classes));

            choice = validation.inputYesNo(
                    "Do you want to enter more student information?(Y/N): ");

        } while (choice.equalsIgnoreCase("Y"));
    }

    /**
     * Sorts students by name from A to Z.
     *
     * @param students list of students
     * @return sorted list of students
     */
    public List<Student> sortStudent(List<Student> students) {
        // Sort students using StudentComparator
        Collections.sort(students, new StudentComparator());

        return students;
    }

    /**
     * Displays student information.
     *
     * @param students list of students
     */
    public void display(List<Student> students) {
        // Traverse all students in list
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);

            System.out.println("------------- Student " + (i + 1) + " -------------");
            System.out.println("Name: " + student.getName());
            System.out.println("Classes: " + student.getClasses());
            System.out.println("Mark: " + student.getMark());
        }
    }

    /**
     * Sorts and displays student information.
     */
    public void processStudents() {
        // Sort student list
        sortStudent(students);

        // Display sorted student list
        display(students);
    }
}
