/**
 * Represents a citizen with a first and last name.
 * Used as the base class for the Looney Tunes State DMV system.
 *
 * @author Chaz Hoang
 * @since 5/24/26
 * @version 1.0
 */
public class Citizen {

    private String firstName;
    private String lastName;

    /**
     * No-arg constructor. Sets firstName and lastName to "No Name".
     */
    public Citizen() {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Constructor that sets firstName and lastName to the provided values.
     *
     * @param inFirst the citizen's first name
     * @param inLast  the citizen's last name
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the citizen's first name.
     *
     * @param inFirst the first name to set
     */
    public void setFirstName(String inFirst) {
        firstName = inFirst;
    }

    /**
     * Returns the citizen's first name.
     *
     * @return firstName
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the citizen's last name.
     *
     * @param inLast the last name to set
     */
    public void setLastName(String inLast) {
        lastName = inLast;
    }

    /**
     * Returns the citizen's last name.
     *
     * @return lastName
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Returns a string with the citizen's first and last name separated by a space.
     *
     * @return "firstName lastName"
     */
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}