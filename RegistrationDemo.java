import java.io.IOException;

/**
 * Driver class for the Looney Tunes State DMV registration system.
 * Demonstrates the full workflow
 *
 * @author Chaz Hoang
 * @Since 5.24.26
 * @version 1.0
 */
public class RegistrationDemo {

    /**
     * Main method  entry point for the DMV registration demo.
     *
     * @param args command-line arguments (not used)
     * @throws IOException if file reading or writing fails
     */
    public static void main(String[] args) throws IOException {

        RegistrationMethods dmv = new RegistrationMethods();

        dmv.setFileNames();

        int size = dmv.getArraySize();

        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);

        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);

        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);

        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}