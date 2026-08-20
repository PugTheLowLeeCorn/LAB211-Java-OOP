package v02;

/**
 * Stores information, marks, average, and classification of a student.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class Student {

    private String name;
    private String classes;
    private double maths;
    private double chemistry;
    private double physics;
    private double average;
    private String type;

    /**
     * Creates a student with basic information and subject marks.
     *
     * @param name student name
     * @param classes student class
     * @param maths mathematics mark
     * @param chemistry chemistry mark
     * @param physics physics mark
     */
    public Student(String name, String classes, double maths,
            double chemistry, double physics) {
        this.name = name;
        this.classes = classes;
        this.maths = maths;
        this.chemistry = chemistry;
        this.physics = physics;
    }

    /**
     * Gets student name.
     *
     * @return student name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets student name.
     *
     * @param name student name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets student class.
     *
     * @return student class
     */
    public String getClasses() {
        return classes;
    }

    /**
     * Sets student class.
     *
     * @param classes student class
     */
    public void setClasses(String classes) {
        this.classes = classes;
    }

    /**
     * Gets mathematics mark.
     *
     * @return mathematics mark
     */
    public double getMaths() {
        return maths;
    }

    /**
     * Sets mathematics mark.
     *
     * @param maths mathematics mark
     */
    public void setMaths(double maths) {
        this.maths = maths;
    }

    /**
     * Gets chemistry mark.
     *
     * @return chemistry mark
     */
    public double getChemistry() {
        return chemistry;
    }

    /**
     * Sets chemistry mark.
     *
     * @param chemistry chemistry mark
     */
    public void setChemistry(double chemistry) {
        this.chemistry = chemistry;
    }

    /**
     * Gets physics mark.
     *
     * @return physics mark
     */
    public double getPhysics() {
        return physics;
    }

    /**
     * Sets physics mark.
     *
     * @param physics physics mark
     */
    public void setPhysics(double physics) {
        this.physics = physics;
    }

    /**
     * Gets student average mark.
     *
     * @return student average mark
     */
    public double getAverage() {
        return average;
    }

    /**
     * Sets student average mark.
     *
     * @param average student average mark
     */
    public void setAverage(double average) {
        this.average = average;
    }

    /**
     * Gets student classification type.
     *
     * @return student classification type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets student classification type.
     *
     * @param type student classification type
     */
    public void setType(String type) {
        this.type = type;
    }
}
