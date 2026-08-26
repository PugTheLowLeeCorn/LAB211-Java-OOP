package l02;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles saving and loading student data and test results.
 *
 * @author Nguyễn Đăng Khoa
 * @since 17/08/2026
 */
public class FileManager {

    // File name used to store student data
    private final String STUDENT_FILE = "students.txt";
    // File name used to store test results
    private final String TEST_FILE = "test_result.txt";

    /**
     * Saves all students to students.txt.
     *
     * @param students list of students
     */
    public void saveStudents(List<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(STUDENT_FILE))) {
            // Write each student as: ID|Name|Semester|Course
            for (Student s : students) {
                writer.write(s.getId() + "|" + s.getStudentName() + "|" + s.getSemester() + "|" + s.getCourseName());
                writer.newLine();
            }
        } catch (IOException e) {
            // Print error message if saving fails
            System.out.println("Error saving student data: " + e.getMessage());
        }
    }

    /**
     * Loads students from students.txt.
     *
     * @return list of students
     */
    public List<Student> loadStudents() {
        // Create an empty list to store loaded students
        List<Student> students = new ArrayList<>();
        File file = new File(STUDENT_FILE);
        // Return empty list if the file does not exist
        if (!file.exists()) {
            return students;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            // Read file line by line
            while ((line = reader.readLine()) != null) {
                // Split each line by the "|" delimiter
                String[] data = line.split("\\|");
                // Only add student if the line has exactly 4 fields
                if (data.length == 4) {
                    students.add(new Student(data[0], data[1], data[2], data[3]));
                }
            }
        } catch (IOException e) {
            // Print error message if loading fails
            System.out.println("Error loading student data: " + e.getMessage());
        }
        // Return the list of loaded students
        return students;
    }

    /**
     * Writes a test message to test_result.txt.
     *
     * @param message test message
     */
    public void logTest(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TEST_FILE, true))) {
            // Append the message and move to the next line
            writer.write(message);
            writer.newLine();
        } catch (IOException e) {
            // Print error message if writing fails
            System.out.println("Error writing test result: " + e.getMessage());
        }
    }

    /**
     * Writes a separator line to the test file.
     */
    public void logSeparator() {
        // Write a separator line for better readability in the test file
        logTest("------------------------------------------------------------");
    }
}
