
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomInputMismatchExceptionTestStudent {

    @Test
    void testExceptionMessage() {
        CustomInputMismatchException exception =
            new CustomInputMismatchException("Invalid input");

        assertEquals("Invalid input", exception.getMessage());
    }

    @Test
    void testExceptionType() {
        CustomInputMismatchException exception =
            new CustomInputMismatchException("Error");

        assertTrue(exception instanceof java.util.InputMismatchException);
    }
}
