package l01;

/**
 * Stores common information of all candidate types.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class Candidate {

    // Stores the unique candidate ID.
    private int candidateId;

    // Stores the candidate first name.
    private String firstName;

    // Stores the candidate last name.
    private String lastName;

    // Stores the candidate birth year.
    private int birthDate;

    // Stores the candidate address.
    private String address;

    // Stores the candidate phone number.
    private String phone;

    // Stores the candidate email.
    private String email;

    // Stores the candidate type.
    private int candidateType;

    /**
     * Creates a candidate with common information.
     *
     * @param candidateId candidate ID
     * @param firstName candidate first name
     * @param lastName candidate last name
     * @param birthDate candidate birth year
     * @param address candidate address
     * @param phone candidate phone number
     * @param email candidate email
     * @param candidateType candidate type
     */
    public Candidate(int candidateId, String firstName, String lastName,
            int birthDate, String address, String phone, String email,
            int candidateType) {
        this.candidateId = candidateId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.candidateType = candidateType;
    }

    /**
     * Gets candidate ID.
     *
     * @return candidate ID
     */
    public int getCandidateId() {
        return candidateId;
    }

    /**
     * Gets candidate first name.
     *
     * @return candidate first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets candidate last name.
     *
     * @return candidate last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets candidate birth year.
     *
     * @return candidate birth year
     */
    public int getBirthDate() {
        return birthDate;
    }

    /**
     * Gets candidate address.
     *
     * @return candidate address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Gets candidate phone number.
     *
     * @return candidate phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Gets candidate email.
     *
     * @return candidate email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets candidate type.
     *
     * @return candidate type
     */
    public int getCandidateType() {
        return candidateType;
    }

    /**
     * Gets candidate full name.
     *
     * @return candidate full name
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
