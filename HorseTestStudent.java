
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HorseTestStudent {
    private Horse horse;

    @BeforeEach
    void setUp() {
        horse = new Horse("Spirit", 4, "Mustang", "Brown");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Spirit", horse.getName());
        assertEquals(4, horse.getAge());
    }

    @Test
    void testEqualsWithSameFields() {
        Horse anotherHorse = new Horse("Spirit", 4, "Mustang", "Brown");
        assertEquals(horse, anotherHorse);
    }

    @Test
    void testNotEqualsWithDifferentAge() {
        Horse differentHorse = new Horse("Spirit", 5, "Mustang", "Brown");
        assertNotEquals(horse, differentHorse);
    }

    @Test
    void testToString() {
        String result = horse.toString();

        assertTrue(result.contains("Spirit"));
        assertTrue(result.contains("4"));
        assertTrue(result.contains("Mustang"));
        assertTrue(result.contains("Brown"));
    }
}
