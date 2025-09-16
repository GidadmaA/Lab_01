import java.util.Scanner;

/**
 * SafeInputObj - object-oriented version of SafeInput.
 * Contains input validation methods for console use.
 */
public class SafeInputObj {
    private Scanner pipe;  // shared Scanner for all input

    /**
     * Default constructor uses System.in
     */
    public SafeInputObj() {
        pipe = new Scanner(System.in);
    }

    /**
     * Alternate constructor takes an existing Scanner
     */
    public SafeInputObj(Scanner scanner) {
        pipe = scanner;
    }

    /**
     * Get a non-empty string
     */
    public String getNonZeroLenString(String prompt) {
        String input = "";
        do {
            System.out.print(prompt);
            input = pipe.nextLine().trim();
            if (input.length() == 0) {
                System.out.println("Input cannot be empty.");
            }
        } while (input.length() == 0);
        return input;
    }

    /**
     * Get an integer
     */
    public int getInt(String prompt) {
        int result = 0;
        boolean valid = false;
        do {
            System.out.print(prompt);
            String line = pipe.nextLine();
            try {
                result = Integer.parseInt(line);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        } while (!valid);
        return result;
    }

    /**
     * Get an integer within a range
     */
    public int getInt(String prompt, int min, int max) {
        int result;
        do {
            result = getInt(prompt);
            if (result < min || result > max) {
                System.out.println("Number must be between " + min + " and " + max);
            }
        } while (result < min || result > max);
        return result;
    }

    /**
     * Get Yes/No confirmation
     */
    public boolean getYNConfirm(String prompt) {
        String response;
        while (true) {
            System.out.print(prompt);
            response = pipe.nextLine().trim().toLowerCase();
            if (response.equals("y") || response.equals("yes")) {
                return true;
            } else if (response.equals("n") || response.equals("no")) {
                return false;
            } else {
                System.out.println("Please enter Y or N.");
            }
        }
    }
}