import java.util.*;
import java.io.*;

/**
 * Provides DMV registration processing methods for the State of Looney Tunes.
 * Handles reading registration data from CSV, writing output files,
 * and flagging overdue or nearly-due vehicle registrations.
 *
 * @author Chaz Hoang
 * @since 5/24/26
 * @version 1.0
 */
public class RegistrationMethods {

    private String inputFileName;
    private String outputFileName;

    /** The current registration month used to determine expiration. */
    public static final int REG_MONTH = 4;

    /** The current registration year used to determine expiration. */
    public static final int REG_YEAR = 2025;

    /**
     * Prompts the user for the path to the input CSV file and the desired
     * output file path. Validates that the input file exists before proceeding.
     */
    public void setFileNames() {
        Scanner keyboard = new Scanner(System.in);

        // Get valid input file path
        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        String path = keyboard.nextLine();
        File inputFile = new File(path);

        while (!inputFile.exists()) {
            System.out.print("File not found. Please re-enter the path to the registrations.csv file: ");
            path = keyboard.nextLine();
            inputFile = new File(path);
        }
        inputFileName = path;

        // Get output file path
        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();
    }

    /**
     * Returns the number of data lines in the input CSV file (excluding the header).
     *
     * @return number of data rows in the CSV file
     * @throws IOException if the input file cannot be read
     */
    public int getArraySize() throws IOException {
        File inputFile = new File(inputFileName);
        Scanner input = new Scanner(inputFile);
        int count = 0;

        input.nextLine(); // skip header
        while (input.hasNextLine()) {
            input.nextLine();
            count++;
        }
        input.close();
        return count;
    }

    /**
     * Reads the CSV input file and populates the provided CarOwner array
     * with one CarOwner object per data row.
     *
     * @param inArray the CarOwner array to populate
     * @throws IOException if the input file cannot be read
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException {
        File inputFile = new File(inputFileName);
        Scanner inputStream = new Scanner(inputFile);

        inputStream.nextLine(); // skip header

        int element = 0;
        while (inputStream.hasNextLine()) {
            String line = inputStream.nextLine();
            String[] tokens = line.split(",");

            // CSV order: last, first, license, month, year
            String last    = tokens[0];
            String first   = tokens[1];
            String license = tokens[2];
            int month      = Integer.parseInt(tokens[3]);
            int year       = Integer.parseInt(tokens[4]);

            inArray[element] = new CarOwner(first, last, license, month, year);
            element++;
        }
        inputStream.close();
    }

    /**
     * Writes a header message and each element of the CarOwner array to the output file.
     * Appends to the file if it already exists.
     *
     * @param inMsg   the section header to print before the array data
     * @param inArray the array of CarOwner objects to print
     * @throws IOException if the output file cannot be written
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException {
        PrintWriter outputStream = new PrintWriter(new FileWriter(outputFileName, true));

        outputStream.println(inMsg);
        for (CarOwner owner : inArray) {
            outputStream.println(owner);
        }
        outputStream.println(); // blank line for spacing
        outputStream.close();
    }

    /**
     * Identifies and returns an array of CarOwner objects whose registrations
     * have expired (more than 12 months old based on REG_MONTH and REG_YEAR).
     *
     * @param inArray the full array of CarOwner objects to check
     * @return a CarOwner array containing only overdue registrations
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;

        // First pass: count overdue owners
        int count = 0;
        for (int i = 0; i < inArray.length; i++) {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            if (totalMonths - ownerMonths > 12) {
                count++;
            }
        }

        // Create result array and second pass: fill it
        CarOwner[] overdue = new CarOwner[count];
        int index = 0;
        for (int i = 0; i < inArray.length; i++) {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            if (totalMonths - ownerMonths > 12) {
                overdue[index] = inArray[i];
                index++;
            }
        }
        return overdue;
    }

    /**
     * Identifies and returns an array of CarOwner objects whose registrations
     * will expire within three months or less (10–12 months old), but are not
     * yet overdue.
     *
     * @param inArray the full array of CarOwner objects to check
     * @return a CarOwner array containing registrations expiring within 3 months
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;

        // First pass: count almost-due owners
        int count = 0;
        for (int i = 0; i < inArray.length; i++) {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 9 && diff <= 12) {
                count++;
            }
        }

        CarOwner[] almostDue = new CarOwner[count];
        int index = 0;
        for (int i = 0; i < inArray.length; i++) {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 9 && diff <= 12) {
                almostDue[index] = inArray[i];
                index++;
            }
        }
        return almostDue;
    }

    /**
     * Returns the file path of the output file.
     *
     * @return outputFileName as a String
     */
    public String getOutputFileName() {
        return outputFileName;
    }
}