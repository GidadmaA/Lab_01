/**
 * ObjInputTest - small demo program for SafeInputObj.
 * Run this to interactively test input methods.
 */
public class ObjInputTest {
    public static void main(String[] args) {
        SafeInputObj input = new SafeInputObj();

        String name = input.getNonZeroLenString("Enter your name: ");
        int age = input.getInt("Enter your age: ");
        int yob = input.getInt("Enter your year of birth (1940 - 2010): ", 1940, 2010);
        boolean confirm = input.getYNConfirm("Do you like Java? (y/n): ");

        System.out.println("\n--- Summary ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Year of Birth: " + yob);
        System.out.println("Likes Java? " + (confirm ? "Yes" : "No"));
    }
}