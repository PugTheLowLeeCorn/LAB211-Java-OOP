package s11;

/**
 * Stores contact information.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class Contact {

    private int id;
    private String fullName;
    private String firstName;
    private String lastName;
    private String group;
    private String address;
    private String phone;

    /**
     * Creates a contact with given information.
     *
     * @param id contact ID
     * @param fullName contact full name
     * @param group contact group
     * @param address contact address
     * @param phone contact phone number
     */
    public Contact(int id, String fullName, String group,
            String address, String phone) {
        // Store contact information
        this.id = id;
        this.fullName = fullName.trim();
        this.group = group;
        this.address = address;
        this.phone = phone;

        // Separate full name into first name and last name
        splitName();
    }

    /**
     * Splits full name into first name and last name.
     */
    private void splitName() {
        // Find the position of the first space
        int firstSpace = fullName.indexOf(" ");

        // If there is no space, use full name as first name
        if (firstSpace == -1) {
            firstName = fullName;
            lastName = "";
        } else {
            // Get characters before first space as first name
            firstName = fullName.substring(0, firstSpace);

            // Get remaining characters as last name
            lastName = fullName.substring(firstSpace + 1).trim();
        }
    }

    /**
     * Gets contact ID.
     *
     * @return contact ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets contact full name.
     *
     * @return contact full name
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Gets contact first name.
     *
     * @return contact first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets contact last name.
     *
     * @return contact last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets contact group.
     *
     * @return contact group
     */
    public String getGroup() {
        return group;
    }

    /**
     * Gets contact address.
     *
     * @return contact address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Gets contact phone number.
     *
     * @return contact phone number
     */
    public String getPhone() {
        return phone;
    }
}