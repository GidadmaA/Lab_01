import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {
    private Person p;

    @BeforeEach
    public void setUp() {
        p = new Person("John", "Doe", "123", "Mr.", 1990);
    }

    @Test
    public void testFullName() {
        assertEquals("John Doe", p.fullName());
    }

    @Test
    public void testFormalName() {
        assertEquals("Mr. John Doe", p.formalName());
    }

    @Test
    public void testGetAge() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        assertEquals(Integer.toString(currentYear - 1990), p.getAge());
    }

    @Test
    public void testGetAgeSpecificYear() {
        assertEquals("30", p.getAge(2020)); // 2020 - 1990 = 30
    }

    @Test
    public void testToCSV() {
        assertEquals("John,Doe,123,Mr.,1990", p.toCSV());
    }

    @Test
    public void testEquals() {
        Person other = new Person("Jane", "Smith", "123", "Dr.", 1985);
        assertTrue(p.equals(other)); // same ID
    }
}
