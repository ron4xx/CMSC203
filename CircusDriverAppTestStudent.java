
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

class CircusDriverAppTestStudent {

    @Test
    void testApplicationExits() {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        try {
            System.setIn(new ByteArrayInputStream("11\n".getBytes()));

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            System.setOut(new PrintStream(output));

            CircusDriverApp.main(new String[0]);

            assertTrue(output.toString().contains("Goodbye!"));

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    @Test
    void testApplicationHandlesInvalidMenuInput() {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        try {
            System.setIn(new ByteArrayInputStream("abc\n11\n".getBytes()));

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            System.setOut(new PrintStream(output));

            CircusDriverApp.main(new String[0]);

            assertTrue(output.toString().contains("Invalid input"));

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}
