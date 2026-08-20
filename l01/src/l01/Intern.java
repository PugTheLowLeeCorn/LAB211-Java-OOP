package l01;

/**
 * Stores information of an intern candidate.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class Intern extends Candidate {

    // Stores the candidate major.
    private String majors;

    // Stores the candidate semester.
    private String semester;

    // Stores the university name.
    private String universityName;

    /**
     * Creates an intern candidate.
     *
     * @param candidateId candidate ID
     * @param firstName candidate first name
     * @param lastName candidate last name
     * @param birthDate candidate birth year
     * @param address candidate address
     * @param phone candidate phone number
     * @param email candidate email
     * @param candidateType candidate type
     * @param majors candidate major
     * @param semester candidate semester
     * @param universityName university name
     */
    public Intern(int candidateId, String firstName, String lastName,
            int birthDate, String address, String phone, String email,
            int candidateType, String majors, String semester,
            String universityName) {
        super(candidateId, firstName, lastName, birthDate, address,
                phone, email, candidateType);
        this.majors = majors;
        this.semester = semester;
        this.universityName = universityName;
    }

    /**
     * Gets candidate major.
     *
     * @return candidate major
     */
    public String getMajors() {
        return majors;
    }

    /**
     * Gets candidate semester.
     *
     * @return candidate semester
     */
    public String getSemester() {
        return semester;
    }

    /**
     * Gets university name.
     *
     * @return university name
     */
    public String getUniversityName() {
        return universityName;
    }
}
