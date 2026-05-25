/**
 * Represents a car owner in the Looney Tunes State DMV system.
 * Extends Citizen and adds vehicle license plate, registration month, and year.
 *
 * @author Chaz Hoang
 * @since 5/24/26
 * @version 1.0
 */
public class CarOwner extends Citizen {

    private String license;
    private int month;
    private int year;

    /**
     * No-arg constructor. Sets firstName and lastName to "No Name",
     * license to "Not Assigned", month to 0, and year to 0.
     */
    public CarOwner() {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Constructor that sets all fields to the provided values.
     *
     * @param inFirst   the owner's first name
     * @param inLast    the owner's last name
     * @param inLicense the vehicle license plate
     * @param inMonth   the registration month
     * @param inYear    the registration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear) {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the vehicle license plate.
     *
     * @param inLicense the license plate string
     */
    public void setLicense(String inLicense) {
        license = inLicense;
    }

    /**
     * Returns the vehicle license plate.
     *
     * @return license
     */
    public String getLicense() {
        return license;
    }

    /**
     * Sets the registration month.
     *
     * @param inMonth the registration month
     */
    public void setMonth(int inMonth) {
        month = inMonth;
    }

    /**
     * Returns the registration month.
     *
     * @return month
     */
    public int getMonth() {
        return month;
    }

    /**
     * Sets the registration year.
     *
     * @param inYear the registration year
     */
    public void setYear(int inYear) {
        year = inYear;
    }

    /**
     * Returns the registration year.
     *
     * @return year
     */
    public int getYear() {
        return year;
    }

    /**
     * Returns a formatted string with the owner's full name, license plate,
     * and registration month/year.
     *
     * @return formatted owner info string
     */
    @Override
    public String toString() {
        return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
    }
}