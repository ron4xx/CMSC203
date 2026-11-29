
/*
 * Class: CMSC203
 * Instructor: [Instructor Name]
 * Description: JUnit tests for the SalesDataUtility
 * class. Tests calculations using ragged 2D arrays.
 * Assignment: 5
 * Due: [Due Date]
 * Platform/compiler: Eclipse
 *
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: [Your Name]
 */

import static org.junit.Assert.*;
import org.junit.Test;

public class SalesDataUtilityTest {

    // Sample ragged 2D array used for testing.
    private double[][] sample = {
        {100.0, 200.0, 300.0},
        {50.0, 75.0},
        {400.0}
    };

    /*
     * Tests whether getTotal correctly adds all
     * sales values in the ragged array.
     */
    @Test
    public void testGetTotal() {

        double total = SalesDataUtility.getTotal(sample);

        assertEquals(1125.0, total, 0.001);
    }

    /*
     * Tests whether getAverage correctly calculates
     * the average of all individual sales values.
     */
    @Test
    public void testGetAverage() {

        double average = SalesDataUtility.getAverage(sample);

        assertEquals(187.5, average, 0.001);
    }

    /*
     * Tests whether getRowTotal correctly calculates
     * the total sales for each department.
     */
    @Test
    public void testGetRowTotal() {

        assertEquals(600.0,
                SalesDataUtility.getRowTotal(sample, 0), 0.001);

        assertEquals(125.0,
                SalesDataUtility.getRowTotal(sample, 1), 0.001);

        assertEquals(400.0,
                SalesDataUtility.getRowTotal(sample, 2), 0.001);
    }

    /*
     * Tests whether getColumnTotal correctly handles
     * columns with different numbers of values.
     */
    @Test
    public void testGetColumnTotal() {

        assertEquals(550.0,
                SalesDataUtility.getColumnTotal(sample, 0), 0.001);

        assertEquals(275.0,
                SalesDataUtility.getColumnTotal(sample, 1), 0.001);

        assertEquals(300.0,
                SalesDataUtility.getColumnTotal(sample, 2), 0.001);
    }

    /*
     * Tests whether getHighestInRow finds the largest
     * sale in each department.
     */
    @Test
    public void testGetHighestInRow() {

        assertEquals(300.0,
                SalesDataUtility.getHighestInRow(sample, 0), 0.001);

        assertEquals(75.0,
                SalesDataUtility.getHighestInRow(sample, 1), 0.001);

        assertEquals(400.0,
                SalesDataUtility.getHighestInRow(sample, 2), 0.001);
    }

    /*
     * Tests whether getLowestInRow finds the smallest
     * sale in each department.
     */
    @Test
    public void testGetLowestInRow() {

        assertEquals(100.0,
                SalesDataUtility.getLowestInRow(sample, 0), 0.001);

        assertEquals(50.0,
                SalesDataUtility.getLowestInRow(sample, 1), 0.001);

        assertEquals(400.0,
                SalesDataUtility.getLowestInRow(sample, 2), 0.001);
    }

    /*
     * Tests whether getHighestInArray finds the
     * largest sale across all departments.
     */
    @Test
    public void testGetHighestInArray() {

        assertEquals(400.0,
                SalesDataUtility.getHighestInArray(sample), 0.001);
    }

    /*
     * Tests whether getLowestInArray finds the
     * smallest sale across all departments.
     */
    @Test
    public void testGetLowestInArray() {

        assertEquals(50.0,
                SalesDataUtility.getLowestInArray(sample), 0.001);
    }

    /*
     * Tests how the utility methods handle an empty
     * array without throwing an exception.
     */
    @Test
    public void testEmptyArray() {

        double[][] empty = new double[0][];

        assertEquals(0.0,
                SalesDataUtility.getTotal(empty), 0.001);

        assertEquals(0.0,
                SalesDataUtility.getAverage(empty), 0.001);

        assertEquals(0.0,
                SalesDataUtility.getHighestInArray(empty), 0.001);

        assertEquals(0.0,
                SalesDataUtility.getLowestInArray(empty), 0.001);
    }
}
