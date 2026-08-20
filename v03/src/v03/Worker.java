package v03;

/**
 * Stores worker information.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class Worker {

    private String code;
    private String name;
    private int age;
    private double salary;
    private String workLocation;

    /**
     * Creates a worker with given information.
     *
     * @param code worker code
     * @param name worker name
     * @param age worker age
     * @param salary worker salary
     * @param workLocation worker location
     */
    public Worker(String code, String name, int age,
            double salary, String workLocation) {
        this.code = code;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.workLocation = workLocation;
    }

    /**
     * Gets worker code.
     *
     * @return worker code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets worker code.
     *
     * @param code worker code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets worker name.
     *
     * @return worker name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets worker name.
     *
     * @param name worker name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets worker age.
     *
     * @return worker age
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets worker age.
     *
     * @param age worker age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Gets worker salary.
     *
     * @return worker salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Sets worker salary.
     *
     * @param salary worker salary
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Gets worker location.
     *
     * @return worker location
     */
    public String getWorkLocation() {
        return workLocation;
    }

    /**
     * Sets worker location.
     *
     * @param workLocation worker location
     */
    public void setWorkLocation(String workLocation) {
        this.workLocation = workLocation;
    }
}
