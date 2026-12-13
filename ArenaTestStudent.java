
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArenaTestStudent {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }


@Test
void testSetSize() {
    arena.setSize(200.0, 100.0);
    assertEquals(200.0, arena.getLength(), 0.001);
    assertEquals(100.0, arena.getWidth(), 0.001);
}

@Test
void testSetColor() {
    arena.setColor("Red");
    assertEquals("Red", arena.getColor());
}

@Test
void testSetBuildingType() {
    arena.setBuildingType("Training Arena");
    assertEquals("Training Arena", arena.getBuildingType());
}

@Test
void testToString() {
    String result = arena.toString();
    assertTrue(result.contains("Blue"));
    assertTrue(result.contains("100.0"));
    assertTrue(result.contains("50.0"));
    assertTrue(result.contains("Arena"));
}
}