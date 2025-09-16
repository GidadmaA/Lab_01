import java.util.Calendar;

/**
 * Person class stores info about a person.
 */
public class Person {
    private String firstName;
    private String lastName;
    private String ID;   // unique ID, should not change
    private String title;
    private int YOB;     // Year of birth

    // Constants for valid YOB range
    public static final int MIN_YOB = 1940;
    public static final int MAX_YOB = 2010;

    // Constructor with all fields
    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;

        // validate YOB
        if (YOB < MIN_YOB || YOB > MAX_YOB) {
            System.out.println("Invalid YOB, setting to 2000 by default.");
            this.YOB = 2000;
        } else {
            this.YOB = YOB;
        }
    }

    // Overloaded constructor without title
    public Person(String firstName, String lastName, String ID, int YOB) {
        this(firstName, lastName, ID, "", YOB);
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }

    // Setters (no setter for ID, YOB usually fixed)
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setTitle(String title) { this.title = title; }

    // Methods
    public String fullName() {
        return firstName + " " + lastName;
    }

    public String formalName() {
        if (title.isEmpty()) {
            return fullName();
        }
        return title + " " + fullName();
    }

    public String getAge() {
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return Integer.toString(year - YOB);
    }

    public String getAge(int year) {
        return Integer.toString(year - YOB);
    }

    public String toCSV() {
        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB;
    }

    public String toJSON() {
        return "{ \"firstName\":\"" + firstName + "\", " +
                "\"lastName\":\"" + lastName + "\", " +
                "\"ID\":\"" + ID + "\", " +
                "\"title\":\"" + title + "\", " +
                "\"YOB\":" + YOB + " }";
    }

    public String toXML() {
        return "<Person>" +
                "<FirstName>" + firstName + "</FirstName>" +
                "<LastName>" + lastName + "</LastName>" +
                "<ID>" + ID + "</ID>" +
                "<Title>" + title + "</Title>" +
                "<YOB>" + YOB + "</YOB>" +
                "</Person>";
    }

    @Override
    public String toString() {
        return formalName() + " (" + ID + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return this.ID.equals(other.ID);
    }

    @Override
    public int hashCode() {
        return ID.hashCode();
    }
}
