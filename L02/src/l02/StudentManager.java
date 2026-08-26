package l02;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * L02 - Manages student information.
 *
 * @author Nguyễn Đăng Khoa CE170420
 * @since 15/08/2026
 */
public class StudentManager {

    // List that stores all students in memory
    private List<Student> studentList;
    private FileManager fileManager;

    /**
     * Constructor: Load students from file when the manager is created.
     */
    public StudentManager() {
        // Load existing students from students.txt
        this.fileManager = new FileManager();
        studentList = fileManager.loadStudents();
    }

    /**
     * Create one or more students.
     */
    public void createStudent() {
        try {
            // Loop to allow creating multiple students
            while (true) {
                System.out.println("\n--- CREATE STUDENT ---");

                // Get and validate student ID (must start with 2 letters)
                String id = Validation.getStudentId("Enter Student ID (must start with 2 letters): ");

                // Check if this ID already exists
                Student oldStudent = findById(id);

                // If ID exists, reuse the old name; otherwise ask for a new name
                String name;
                if (oldStudent != null) {
                    name = oldStudent.getStudentName();
                } else {
                    name = Validation.getStudentName("Enter Student Name: ");
                }

                // Display the name if the student already exists
                if (oldStudent != null) {
                    System.out.println("Student Name: " + name);
                }

                // Get and validate semester
                String semester = Validation.getSemester("Enter Semester: ");

                // Get course name from user choice (1.Java 2..Net 3.C/C++)
                String course = Validation.getCourseName();

                // Check for duplicate: same ID + same semester + same course
                if (hasSameSemesterAndCourse(id, semester, course)) {
                    System.out.println("This student already studies this course in this semester.");
                    continue; // Skip to next loop iteration
                }

                // Add the new student to the list
                studentList.add(new Student(id, name, semester, course));

                // Save the updated list to file
                fileManager.saveStudents(studentList);

                System.out.println("Student created successfully!");

                // Ask if user wants to create another student
                if (Validation.getYesNo("Do you want to create another student (Y/N)? ").equals("N")) {
                    break; // Exit the loop
                }
            }
        } catch (Exception e) {
            // Catch any unexpected error
            System.out.println("Error while creating student: " + e.getMessage());
        }
    }

    /**
     * Find students by name (or part of name) and sort the result by name.
     */
    public void findAndSort() {
        try {
            // Check if the list is empty
            if (studentList.isEmpty()) {
                System.out.println("Student list is empty.");
                return;
            }

            // Get search keyword and convert to lowercase
            String keyword = Validation.getNonEmptyString("Enter student name (or part of name) to search: ").toLowerCase();

            // Temporary list to store matching students
            List<Student> result = new ArrayList<>();

            // Search for students whose name contains the keyword
            for (Student s : studentList) {
                if (s.getStudentName().toLowerCase().contains(keyword)) {
                    result.add(s);
                }
            }

            // No matching student found
            if (result.isEmpty()) {
                System.out.println("No student found.");
                return;
            }

            // Sort the result by student name (case-insensitive)
            Collections.sort(result, Comparator.comparing(Student::getCourseName, String.CASE_INSENSITIVE_ORDER));

            // Print header
            System.out.println("\n--- FIND AND SORT RESULT ---");
            System.out.printf("%-20s | %-10s | %-10s%n", "Student name", "Semester", "Course Name");

            // Print each matching student
            for (Student s : result) {
                System.out.println(s);
            }
        } catch (Exception e) {
            System.out.println("Error while finding/sorting: " + e.getMessage());
        }
    }

    /**
     * Update or delete a student by ID. Display all records of that ID for the
     * user to choose.
     */
    public void updateOrDelete() {
        try {
            // Check if the list is empty
            if (studentList.isEmpty()) {
                System.out.println("Student list is empty.");
                return;
            }

            // Get student ID to search
            String id = Validation.getStudentId("Enter Student ID to find: ");

            // Get all records that have the same ID
            List<Student> foundList = findAllById(id);

            // Student not found
            if (foundList.isEmpty()) {
                System.out.println("Student not found.");
                return;
            }

            // Display the list of found records
            System.out.println("\n--- FOUND STUDENT(S) ---");
            System.out.printf("%-5s | %-15s | %-12s | %-10s | %-10s%n", "No.", "ID", "Student name", "Semester", "Course");
            System.out.println("---------------------------------------------------------------");

            for (int i = 0; i < foundList.size(); i++) {
                Student s = foundList.get(i);
                System.out.printf("%-5d | %-15s | %-12s | %-10s | %-10s%n",
                        (i + 1), s.getId(), s.getStudentName(), s.getSemester(), s.getCourseName());
            }

            // If only 1 record found, auto-select it; otherwise ask the user
            int choiceIndex;
            if (foundList.size() == 1) {
                choiceIndex = 0;
                System.out.println("\nOnly 1 record found. Auto selected.");
            } else {
                System.out.print("\nEnter the number of the record you want to process: ");
                choiceIndex = Validation.getChoice(1, foundList.size()) - 1;
            }

            Student selectedStudent = foundList.get(choiceIndex);
            System.out.println("\nSelected: " + selectedStudent.getStudentName() + " | "
                    + selectedStudent.getSemester() + " | " + selectedStudent.getCourseName());

            // Ask user to choose Update or Delete
            if (Validation.getUpdateOrDelete("Do you want to update (U) or delete (D) student? ").equals("U")) {
                // Call update method
                updateStudent(selectedStudent);
            } else {
                // Remove the student from the list
                studentList.remove(selectedStudent);
                // Save the updated list to file
                fileManager.saveStudents(studentList);
                System.out.println("Student deleted successfully!");
            }
        } catch (Exception e) {
            System.out.println("Error while update/delete: " + e.getMessage());
        }
    }

    /**
     * Update information of an existing student.
     *
     * @param student the student object to update
     */
    private void updateStudent(Student student) {
        System.out.println("\n--- UPDATE STUDENT ---");

        // Flag to check whether any real change was made
        boolean isChanged = false;

        // ===== 1. Update name =====
        String newName = Validation.getString("Enter new Student Name [" + student.getStudentName() + "]: ");
        if (!newName.isEmpty()) {
            if (newName.matches("^[A-Za-z ]+$")) {
                if (!newName.equalsIgnoreCase(student.getStudentName())) {
                    // A student ID represents one student, so update all records with the same ID
                    for (Student s : studentList) {
                        if (s.getId().equalsIgnoreCase(student.getId())) {
                            s.setStudentName(newName);
                        }
                    }
                    isChanged = true;
                }
            } else {
                System.out.println("Student name must contain only letters and spaces.");
            }
        }

        // ===== 2. Update semester =====
        String newSemester = Validation.getString("Enter new Semester [" + student.getSemester() + "]: ");
        if (!newSemester.isEmpty()) {
            if (!newSemester.matches("^[A-Za-z0-9]+$")) {
                System.out.println("Semester must contain only letters and numbers.");
            } else if (hasSameSemesterAndCourse(student.getId(), newSemester, student.getCourseName(), student)) {
                System.out.println("This student already studies this course in this semester.");
            } else {
                if (!newSemester.equalsIgnoreCase(student.getSemester())) {
                    student.setSemester(newSemester);
                    isChanged = true;
                }
            }
        }

        // ===== 3. Update course =====
        if (Validation.getYesNo("Do you want to change course (Y/N)? ").equals("Y")) {
            String newCourse = Validation.getCourseName();
            if (hasSameSemesterAndCourse(student.getId(), student.getSemester(), newCourse, student)) {
                System.out.println("This student already studies this course in this semester.");
            } else {
                if (!newCourse.equalsIgnoreCase(student.getCourseName())) {
                    student.setCourseName(newCourse);
                    isChanged = true;
                }
            }
        }

        // ===== 4. Save and show success only when real changes were made =====
        if (isChanged) {
            fileManager.saveStudents(studentList);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("No changes were made.");
        }
    }

    /**
     * Display a report: count how many times each student studies each course.
     */
    public void report() {
        try {
            // Check if the list is empty
            if (studentList.isEmpty()) {
                System.out.println("Student list is empty.");
                return;
            }

            // Map to count occurrences of (StudentName + Course)
            Map<String, Integer> countMap = new HashMap<>();
            // Map to store student name by key
            Map<String, String> nameMap = new HashMap<>();
            // Map to store course name by key
            Map<String, String> courseMap = new HashMap<>();

            // Build the maps
            for (Student s : studentList) {
                // Key format: "StudentName|CourseName"
                String key = s.getId() + "|" + s.getStudentName() + "|" + s.getCourseName();
                // Increase the count
                countMap.put(key, countMap.getOrDefault(key, 0) + 1);
                // Store name and course for later display
                nameMap.put(key, s.getStudentName());
                courseMap.put(key, s.getCourseName());
            }

            // Print table header
            System.out.println("\n+-----+----------------------+--------+-----------------+");
            System.out.println("| No. | Student name         | Course | Total of course |");
            System.out.println("+-----+----------------------+--------+-----------------+");

            // Print each row
            int no = 1;
            for (String key : countMap.keySet()) {
                System.out.printf("| %3d | %-20s | %-6s | %15d |%n",
                        no++, nameMap.get(key), courseMap.get(key), countMap.get(key));
            }

            // Print table footer
            System.out.println("+-----+----------------------+--------+-----------------+");
        } catch (Exception e) {
            System.out.println("Error while generating report: " + e.getMessage());
        }
    }

    /**
     * Check if a student with the same ID, semester and course already exists.
     * (Used when creating a new student)
     */
    private boolean hasSameSemesterAndCourse(String id, String semester, String course) {
        for (Student s : studentList) {
            if (s.getId().equalsIgnoreCase(id)
                    && s.getSemester().equalsIgnoreCase(semester)
                    && s.getCourseName().equalsIgnoreCase(course)) {
                return true; // Duplicate found
            }
        }
        return false; // No duplicate
    }

    /**
     * Check for duplicate while updating (ignore the current student being
     * updated).
     */
    private boolean hasSameSemesterAndCourse(String id, String semester, String course, Student currentStudent) {
        for (Student s : studentList) {
            // Skip the student that is currently being updated
            if (s != currentStudent
                    && s.getId().equalsIgnoreCase(id)
                    && s.getSemester().equalsIgnoreCase(semester)
                    && s.getCourseName().equalsIgnoreCase(course)) {
                return true; // Duplicate found
            }
        }
        return false; // No duplicate
    }

    /**
     * Find a student by ID (case-insensitive). Only returns the first matching
     * record.
     *
     * @param id student ID to search
     * @return the Student object if found, otherwise null
     */
    private Student findById(String id) {
        for (Student s : studentList) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s; // Found
            }
        }
        return null; // Not found
    }

    /**
     * Find all students that have the same ID (case-insensitive).
     *
     * @param id student ID to search
     * @return list of Students that have the matching ID
     */
    private List<Student> findAllById(String id) {
        List<Student> result = new ArrayList<>();
        for (Student s : studentList) {
            if (s.getId().equalsIgnoreCase(id)) {
                result.add(s);
            }
        }
        return result;
    }

    /**
     * Get the total number of students in the list.
     *
     * @return size of studentList
     */
    public int getSize() {
        return studentList.size();
    }
}
