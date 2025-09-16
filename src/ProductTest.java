import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    private Product p;

    @BeforeEach
    public void setUp() {
        p = new Product("Laptop", "Gaming Laptop", "P001", 1200.50);
    }

    @Test
    public void testToCSV() {
        assertEquals("Laptop,Gaming Laptop,P001,1200.5", p.toCSV());
    }

    @Test
    public void testToString() {
        assertEquals("Laptop (P001) $1200.5", p.toString());
    }

    @Test
    public void testSetters() {
        p.setName("Desktop");
        p.setDescription("Office Desktop");
        p.setCost(899.99);
        assertEquals("Desktop", p.getName());
        assertEquals("Office Desktop", p.getDescription());
        assertEquals(899.99, p.getCost());
    }

    @Test
    public void testEquals() {
        Product same = new Product("Tablet", "Another tablet", "P001", 300.0);
        assertTrue(p.equals(same)); // same ID
    }
}