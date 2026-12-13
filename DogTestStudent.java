
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DogTestStudent {
    private Dog dog;

    @BeforeEach
    void setUp() {
        dog = new Dog("Buddy", 5, "Labrador", "Brown");
    }

    @Test
    void testGetNameAndAge() {
        assertEquals("Buddy", dog.getName());
        assertEquals(5, dog.getAge());
    }

    @Test
    void testEqualsSameFields() {
        Dog anotherDog = new Dog("Buddy", 5, "Labrador", "Brown");
        assertEquals(dog, anotherDog);
    }

    @Test
    void testNotEqualsDifferentFields() {
        Dog differentDog = new Dog("Max", 5, "Labrador", "Brown");
        assertNotEquals(dog, differentDog);
    }

    @Test
    void testClone() {
        Dog clonedDog = dog.clone();

        assertEquals(dog, clonedDog);
        assertNotSame(dog, clonedDog);
    }
}
