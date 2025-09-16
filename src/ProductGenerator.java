import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * ProductGenerator - lets user create Product objects and save to CSV.
 */
public class ProductGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();

        System.out.println("Product Generator - enter info, save to ProductTestData.txt");

        boolean more = true;
        while (more) {
            System.out.print("Enter product name: ");
            String name = in.nextLine().trim();

            System.out.print("Enter product description: ");
            String description = in.nextLine().trim();

            System.out.print("Enter product ID: ");
            String ID = in.nextLine().trim();

            System.out.print("Enter product cost: ");
            double cost = Double.parseDouble(in.nextLine().trim());

            Product p = new Product(name, description, ID, cost);
            products.add(p);

            System.out.print("Add another product? (y/n): ");
            String again = in.nextLine();
            if (!again.equalsIgnoreCase("y")) {
                more = false;
            }
        }

        try (PrintWriter out = new PrintWriter(new FileWriter("ProductTestData.txt"))) {
            for (Product p : products) {
                out.println(p.toCSV());
            }
            System.out.println("Saved " + products.size() + " products to ProductTestData.txt");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        in.close();
    }
}