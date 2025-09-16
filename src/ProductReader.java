import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * ProductReader - reads Product objects from CSV file.
 */
public class ProductReader {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("ProductTestData.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String name = parts[0];
                    String description = parts[1];
                    String ID = parts[2];
                    double cost = Double.parseDouble(parts[3]);
                    Product p = new Product(name, description, ID, cost);
                    products.add(p);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Display products
        for (Product p : products) {
            System.out.println(p);
        }
    }
}