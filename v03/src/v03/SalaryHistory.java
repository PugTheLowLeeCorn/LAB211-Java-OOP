package v03;

/**
 * Stores information about a worker salary adjustment.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class SalaryHistory {

    private String code;
    private String name;
    private int age;
    private double salary;
    private SalaryStatus status;
    private String date;

    /**
     * Creates a salary history record.
     *
     * @param code worker code
     * @param name worker name
     * @param age worker age
     * @param salary worker salary after adjustment
     * @param status salary adjustment status
     * @param date adjustment date
     */
    public SalaryHistory(String code, String name, int age,
            double salary, SalaryStatus status, String date) {
        this.code = code;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.status = status;
        this.date = date;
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
     * Gets worker name.
     *
     * @return worker name
     */
    public String getName() {
        return name;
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
     * Gets worker salary after adjustment.
     *
     * @return worker salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Gets salary adjustment status.
     *
     * @return salary status
     */
    public SalaryStatus getStatus() {
        return status;
    }

    /**
     * Gets salary adjustment date.
     *
     * @return adjustment date
     */
    public String getDate() {
        return date;
    }
}
