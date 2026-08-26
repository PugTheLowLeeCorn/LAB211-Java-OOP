package l02;

/**
 * L02 - Represents a student with basic information.
 *
 * @author Nguyễn Đăng Khoa CE170420
 * @since 15/08/2026
 */
public class Student {

    private String id;
    private String studentName;
    private String semester;
    private String courseName;

    /**
     * Default constructor.
     */
    public Student() {
    }

    /**
     * Fully parameterized constructor.
     *
     * @param id Student ID
     * @param studentName Student name
     * @param semester Semester
     * @param courseName Course name
     */
    public Student(String id, String studentName, String semester, String courseName) {
        this.id = id;
        this.studentName = studentName;
        this.semester = semester;
        this.courseName = courseName;
    }

    /**
     * Gets the student ID.
     *
     * @return student ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the student ID.
     *
     * @param id new student ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the student name.
     *
     * @return student name
     */
    public String getStudentName() {
        return studentName;
    }

    /**
     * Sets the student name.
     *
     * @param studentName new student name
     */
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    /**
     * Gets the semester.
     *
     * @return semester
     */
    public String getSemester() {
        return semester;
    }

    /**
     * Sets the semester.
     *
     * @param semester new semester
     */
    public void setSemester(String semester) {
        this.semester = semester;
    }

    /**
     * Gets the course name.
     *
     * @return course name
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * Sets the course name.
     *
     * @param courseName new course name
     */
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    /**
     * Returns formatted student information.
     *
     * @return formatted student information
     */
    @Override
    public String toString() {
        return String.format("%-20s | %-10s | %-10s", studentName, semester, courseName);
    }
}
