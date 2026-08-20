package l01;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Reads and writes candidate data from one data file.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 14/08/2026
 */
public class DataFile {

    // Stores the name of the candidate data file.
    private final String fileName;

    /**
     * Creates a data file handler.
     *
     * @param fileName candidate data file name
     */
    public DataFile(String fileName) {
        // Store the file name for reading and writing.
        this.fileName = fileName;
    }

    /**
     * Reads all candidates from the data file.
     *
     * @return list of candidates read from the file
     */
    public ArrayList<Candidate> readCandidates() {
        // Create a list to store candidates read from the file.
        ArrayList<Candidate> candidates = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(fileName))) {

            String line;

            // Read the file line by line.
            while ((line = reader.readLine()) != null) {

                // A candidate record starts with an ID line.
                if (line.startsWith("ID: ")) {

                    // Read common candidate information.
                    int candidateId = Integer.parseInt(
                            line.substring(4).trim());

                    String fullName = readValue(
                            reader.readLine());

                    int birthDate = Integer.parseInt(
                            readValue(reader.readLine()));

                    String address = readValue(
                            reader.readLine());

                    String phone = readValue(
                            reader.readLine());

                    String email = readValue(
                            reader.readLine());

                    int candidateType = Integer.parseInt(
                            readValue(reader.readLine()));

                    // Read the first detail line of the candidate.
                    String detailLine = reader.readLine();

                    // Create an Experience candidate.
                    if (candidateType == 0) {
                        int expInYear = Integer.parseInt(
                                readValue(detailLine));

                        String proSkill = readValue(
                                reader.readLine());

                        candidates.add(createExperience(
                                candidateId,
                                fullName,
                                birthDate,
                                address,
                                phone,
                                email,
                                expInYear,
                                proSkill));

                        // Create a Fresher candidate.
                    } else if (candidateType == 1) {
                        String graduationDate = readValue(
                                detailLine);

                        String graduationRank = readValue(
                                reader.readLine());

                        String education = readValue(
                                reader.readLine());

                        candidates.add(createFresher(
                                candidateId,
                                fullName,
                                birthDate,
                                address,
                                phone,
                                email,
                                graduationDate,
                                graduationRank,
                                education));

                        // Create an Intern candidate.
                    } else if (candidateType == 2) {
                        String majors = readValue(
                                detailLine);

                        String semester = readValue(
                                reader.readLine());

                        String universityName = readValue(
                                reader.readLine());

                        candidates.add(createIntern(
                                candidateId,
                                fullName,
                                birthDate,
                                address,
                                phone,
                                email,
                                majors,
                                semester,
                                universityName));
                    }

                    // Skip the separator before the next record.
                    reader.readLine();
                }
            }

        } catch (FileNotFoundException e) {
            // Allow the program to continue when the file does not exist.
            System.out.println(
                    "Data file not found. A new file will be created when you exit.");

        } catch (IOException | NumberFormatException e) {
            // Handle file reading or invalid numeric data.
            System.out.println(
                    "Cannot read candidate data file.");
        }

        // Return all candidates loaded from the file.
        return candidates;
    }

    /**
     * Writes all candidates to the data file.
     *
     * @param candidates list of candidates
     */
    public void writeCandidates(ArrayList<Candidate> candidates) {
        try (PrintWriter writer = new PrintWriter(fileName)) {

            // Write the file title.
            writer.println("LIST OF CANDIDATES");

            // Write every candidate in the list.
            for (Candidate candidate : candidates) {

                // Write common candidate information.
                writer.println(
                        "ID: " + candidate.getCandidateId());

                writer.println(
                        "Full Name: " + candidate.getFullName());

                writer.println(
                        "Birth Date: " + candidate.getBirthDate());

                writer.println(
                        "Address: " + candidate.getAddress());

                writer.println(
                        "Phone: " + candidate.getPhone());

                writer.println(
                        "Email: " + candidate.getEmail());

                writer.println(
                        "Candidate Type: "
                        + candidate.getCandidateType());

                // Write Experience-specific information.
                if (candidate instanceof Experience) {
                    Experience experience
                            = (Experience) candidate;

                    writer.println(
                            "Year of Experience: "
                            + experience.getExpInYear());

                    writer.println(
                            "Professional Skill: "
                            + experience.getProSkill());
                }

                // Write Fresher-specific information.
                if (candidate instanceof Fresher) {
                    Fresher fresher
                            = (Fresher) candidate;

                    writer.println(
                            "Graduation Date: "
                            + fresher.getGraduationDate());

                    writer.println(
                            "Graduation Rank: "
                            + fresher.getGraduationRank());

                    writer.println(
                            "Education: "
                            + fresher.getEducation());
                }

                // Write Intern-specific information.
                if (candidate instanceof Intern) {
                    Intern intern
                            = (Intern) candidate;

                    writer.println(
                            "Majors: "
                            + intern.getMajors());

                    writer.println(
                            "Semester: "
                            + intern.getSemester());

                    writer.println(
                            "University Name: "
                            + intern.getUniversityName());
                }

                // Separate records in the data file.
                writer.println(
                        "--------------------------------");
            }

        } catch (FileNotFoundException e) {
            // Handle the case when the data file cannot be created.
            System.out.println(
                    "Cannot create candidate data file.");
        }
    }

    /**
     * Gets the value after the colon in a data line.
     *
     * @param line data line
     * @return text value of the line
     */
    private String readValue(String line) {
        // Find the position of the colon and return the value after it.
        int index = line.indexOf(": ");
        return line.substring(index + 2).trim();
    }

    /**
     * Creates an experience candidate from file data.
     *
     * @param candidateId candidate ID
     * @param fullName candidate full name
     * @param birthDate candidate birth year
     * @param address candidate address
     * @param phone candidate phone number
     * @param email candidate email
     * @param expInYear year of experience
     * @param proSkill professional skill
     * @return experience candidate
     */
    private Experience createExperience(
            int candidateId,
            String fullName,
            int birthDate,
            String address,
            String phone,
            String email,
            int expInYear,
            String proSkill) {

        // Split the full name into first name and last name.
        String[] name = splitName(fullName);

        // Create the Experience object with candidate type 0.
        return new Experience(
                candidateId,
                name[0],
                name[1],
                birthDate,
                address,
                phone,
                email,
                0,
                expInYear,
                proSkill);
    }

    /**
     * Creates a fresher candidate from file data.
     *
     * @param candidateId candidate ID
     * @param fullName candidate full name
     * @param birthDate candidate birth year
     * @param address candidate address
     * @param phone candidate phone number
     * @param email candidate email
     * @param graduationDate graduation date
     * @param graduationRank graduation rank
     * @param education education
     * @return fresher candidate
     */
    private Fresher createFresher(
            int candidateId,
            String fullName,
            int birthDate,
            String address,
            String phone,
            String email,
            String graduationDate,
            String graduationRank,
            String education) {

        // Split the full name into first name and last name.
        String[] name = splitName(fullName);

        // Create the Fresher object with candidate type 1.
        return new Fresher(
                candidateId,
                name[0],
                name[1],
                birthDate,
                address,
                phone,
                email,
                1,
                graduationDate,
                graduationRank,
                education);
    }

    /**
     * Creates an intern candidate from file data.
     *
     * @param candidateId candidate ID
     * @param fullName candidate full name
     * @param birthDate candidate birth year
     * @param address candidate address
     * @param phone candidate phone number
     * @param email candidate email
     * @param majors candidate major
     * @param semester candidate semester
     * @param universityName university name
     * @return intern candidate
     */
    private Intern createIntern(
            int candidateId,
            String fullName,
            int birthDate,
            String address,
            String phone,
            String email,
            String majors,
            String semester,
            String universityName) {

        // Split the full name into first name and last name.
        String[] name = splitName(fullName);

        // Create the Intern object with candidate type 2.
        return new Intern(
                candidateId,
                name[0],
                name[1],
                birthDate,
                address,
                phone,
                email,
                2,
                majors,
                semester,
                universityName);
    }

    /**
     * Splits a full name into first name and remaining name.
     *
     * @param fullName full name
     * @return array containing first name and remaining name
     */
    private String[] splitName(String fullName) {
        // Remove unnecessary spaces from the full name.
        String trimmedName = fullName.trim();

        // Find the first space between the name parts.
        int index = trimmedName.indexOf(' ');

        // Return an empty last name when no space exists.
        if (index == -1) {
            return new String[]{
                trimmedName, ""
            };
        }

        // Separate the first name from the remaining name.
        return new String[]{
            trimmedName.substring(0, index),
            trimmedName.substring(index + 1).trim()
        };
    }
}
