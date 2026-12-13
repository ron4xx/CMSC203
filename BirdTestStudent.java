
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BirdTestStudent {

    @Test
    void testConstructorAndGetters() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

        assertEquals("Tweety", bird.getName());
        assertEquals(2, bird.getAge());
    }

    @Test
    void testEqualsWithSameAttributes() {
        Bird bird1 = new Bird("Tweety", 2, "Canary", "Yellow");
        Bird bird2 = new Bird("Tweety", 2, "Canary", "Yellow");

        assertEquals(bird1, bird2);
    }

    @Test
    void testEqualsWithDifferentAttributes() {
        Bird bird1 = new Bird("Tweety", 2, "Canary", "Yellow");
        Bird bird2 = new Bird("Polly", 3, "Parrot", "Green");

        assertNotEquals(bird1, bird2);
    }

    @Test
    void testHashCode() {
        Bird bird1 = new Bird("Tweety", 2, "Canary", "Yellow");
        Bird bird2 = new Bird("Tweety", 2, "Canary", "Yellow");

        assertEquals(bird1.hashCode(), bird2.hashCode());
    }

    @Test
    void testToString() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

        String expected = "Bird [Name: Tweety, Age: 2, Species: Canary, Color: Yellow]";

        assertEquals(expected, bird.toString());
    }

    @Test
    void testMove() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));
            bird.move();
            assertEquals("Tweety is flying." + System.lineSeparator(),
                    output.toString());
        } finally {
            System.setOut(original);
        }
    }

    @Test
    void testMakeSound() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));
            bird.makeSound();
            assertEquals("Chirp! Chirp!" + System.lineSeparator(),
                    output.toString());
        } finally {
            System.setOut(original);
        }
    }
}
