import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * PersonGenerator - lets user create Person objects and save to CSV.
 */
public class PersonGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Person> people = new ArrayList<>();

        System.out.println("Person Generator - enter info, save to PersonTestData.txt");

        boolean more = true;
        while (more) {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter first name: ");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter last name: ");
            String ID = SafeInput.getNonZeroLenString(in, "Enter ID: ");
            String title = SafeInput.getNonZeroLenString(in, "Enter title (or type 'none'): ");
            if (title.equalsIgnoreCase("none")) {
                title = "";
            }
            int YOB = SafeInput.getInt(in, "Enter year of birth: ", Person.MIN_YOB, Person.MAX_YOB);

            Person p = new Person(firstName, lastName, ID, title, YOB);
            people.add(p);

            more = SafeInput.getYNConfirm(in, "Add another person? (Y/N): ");
        }

        try (PrintWriter out = new PrintWriter(new FileWriter("PersonTestData.txt"))) {
            for (Person p : people) {
                out.println(p.toCSV());
            }
            System.out.println("Saved " + people.size() + " people to PersonTestData.txt");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
