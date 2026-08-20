package l01;

/**
 * Stores information of an experience candidate.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class Experience extends Candidate {

    // Stores the number of years of experience.
    private int expInYear;

    // Stores the professional skill.
    private String proSkill;

    /**
     * Creates an experience candidate.
     *
     * @param candidateId candidate ID
     * @param firstName candidate first name
     * @param lastName candidate last name
     * @param birthDate candidate birth year
     * @param address candidate address
     * @param phone candidate phone number
     * @param email candidate email
     * @param candidateType candidate type
     * @param expInYear year of experience
     * @param proSkill professional skill
     */
    public Experience(int candidateId, String firstName, String lastName,
            int birthDate, String address, String phone, String email,
            int candidateType, int expInYear, String proSkill) {
        super(candidateId, firstName, lastName, birthDate, address,
                phone, email, candidateType);
        this.expInYear = expInYear;
        this.proSkill = proSkill;
    }

    /**
     * Gets year of experience.
     *
     * @return year of experience
     */
    public int getExpInYear() {
        return expInYear;
    }

    /**
     * Gets professional skill.
     *
     * @return professional skill
     */
    public String getProSkill() {
        return proSkill;
    }
}
