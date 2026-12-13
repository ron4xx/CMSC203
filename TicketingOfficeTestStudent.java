
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TicketingOfficeTestStudent {

    @Test
    void testConstructor() {
        TicketingOffice office =
            new TicketingOffice("White", 40.0, 25.0);

        assertEquals("White", office.getColor());
        assertEquals(40.0, office.getLength());
        assertEquals(25.0, office.getWidth());
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
    void testSetSize() {
        TicketingOffice office =
            new TicketingOffice("White", 40.0, 25.0);

        office.setSize(60.0, 30.0);

        assertEquals(60.0, office.getLength());
        assertEquals(30.0, office.getWidth());
    }

    @Test
    void testSetColor() {
        TicketingOffice office =
            new TicketingOffice("White", 40.0, 25.0);

        office.setColor("Blue");

        assertEquals("Blue", office.getColor());
    }

    @Test
    void testSetBuildingType() {
        TicketingOffice office =
            new TicketingOffice("White", 40.0, 25.0);

        office.setBuildingType("Main Office");

        assertEquals("Main Office", office.getBuildingType());
    }

    @Test
    void testToString() {
        TicketingOffice office =
            new TicketingOffice("White", 40.0, 25.0);

        assertTrue(office.toString().contains("White"));
        assertTrue(office.toString().contains("Ticketing Office"));
    }
}
