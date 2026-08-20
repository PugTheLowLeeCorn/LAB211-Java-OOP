package s17;

/**
 * Represents a person with name, address and salary.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class Person {

    // Stores the person's name.
    private String name;

    // Stores the person's address.
    private String address;

    // Stores the person's salary.
    private double salary;

    /**
     * Creates a person with the given information.
     *
     * @param name person's name
     * @param address person's address
     * @param salary person's salary
     */
    public Person(
            String name,
            String address,
            double salary) {

        // Store the person's name.
        this.name = name;

        // Store the person's address.
        this.address = address;

        // Store the person's salary.
        this.salary = salary;
    }

    /**
     * Gets the person's name.
     *
     * @return person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the person's name.
     *
     * @param name person's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the person's address.
     *
     * @return person's address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the person's address.
     *
     * @param address person's address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the person's salary.
     *
     * @return person's salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Sets the person's salary.
     *
     * @param salary person's salary
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }
}
