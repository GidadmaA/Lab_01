import java.util.Scanner;

/**
 * SafeInput - simple console input helpers.
 */
public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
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

    public static int getInt(Scanner pipe, String prompt) {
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

    public static int getInt(Scanner pipe, String prompt, int min, int max) {
        int result;
        do {
            result = getInt(pipe, prompt);
            if (result < min || result > max) {
                System.out.println("Number must be between " + min + " and " + max);
            }
        } while (result < min || result > max);
        return result;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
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