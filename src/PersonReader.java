import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * PersonReader - reads Person objects from CSV file.
 */
public class PersonReader {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("PersonTestData.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String firstName = parts[0];
                    String lastName = parts[1];
                    String ID = parts[2];
                    String title = parts[3];
                    int YOB = Integer.parseInt(parts[4]);
                    Person p = new Person(firstName, lastName, ID, title, YOB);
                    people.add(p);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Display people
        for (Person p : people) {
            System.out.println(p + " | Age: " + p.getAge());
        }
    }
}