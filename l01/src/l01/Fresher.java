package l01;

/**
 * Stores information of a fresher candidate.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class Fresher extends Candidate {

    // Stores the graduation date.
    private String graduationDate;

    // Stores the graduation rank.
    private String graduationRank;

    // Stores the graduated university.
    private String education;

    /**
     * Creates a fresher candidate.
     *
     * @param candidateId candidate ID
     * @param firstName candidate first name
     * @param lastName candidate last name
     * @param birthDate candidate birth year
     * @param address candidate address
     * @param phone candidate phone number
     * @param email candidate email
     * @param candidateType candidate type
     * @param graduationDate graduation date
     * @param graduationRank graduation rank
     * @param education graduated university
     */
    public Fresher(int candidateId, String firstName, String lastName,
            int birthDate, String address, String phone, String email,
            int candidateType, String graduationDate, String graduationRank,
            String education) {
        super(candidateId, firstName, lastName, birthDate, address,
                phone, email, candidateType);
        this.graduationDate = graduationDate;
        this.graduationRank = graduationRank;
        this.education = education;
    }

    /**
     * Gets graduation date.
     *
     * @return graduation date
     */
    public String getGraduationDate() {
        return graduationDate;
    }

    /**
     * Gets graduation rank.
     *
     * @return graduation rank
     */
    public String getGraduationRank() {
        return graduationRank;
    }

    /**
     * Gets graduated university.
     *
     * @return graduated university
     */
    public String getEducation() {
        return education;
    }
}
