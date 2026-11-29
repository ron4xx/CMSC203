
/*
 * Class: CMSC203
 * Instructor: prof Garry Thai
 * Description: this just c ontains static utility methods
 * for calculating store sales statistics.
 * Assignment: 5
 * Due: 11/28/26
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Meron Sebhatu
 */

public class SalesDataUtility {

    /*
     * Calculates the total of all sales in the
     * ragged 2D array and returns the result.
     */
    public static double getTotal(double[][] data) {

        double total = 0;

        if (data == null) {
            return 0;
        }

        for (int r = 0; r < data.length; r++) {

            if (data[r] != null) {

                for (int c = 0; c < data[r].length; c++) {

                    total += data[r][c];

                }
            }
        }

        return total;
    }

    /*
     * Calculates the average of all individual
     * sales values in the ragged 2D array.
     */
    public static double getAverage(double[][] data) {

        double total = 0;
        int count = 0;

        if (data == null) {
            return 0;
        }

        for (int r = 0; r < data.length; r++) {

            if (data[r] != null) {

                for (int c = 0; c < data[r].length; c++) {

                    total += data[r][c];
                    count++;

                }
            }
        }

        if (count == 0) {
            return 0;
        }

        return total / count;
    }

    /*
     * Calculates the total sales for a specific
     * department (row) in the array.
     */
    public static double getRowTotal(double[][] data, int row) {

        double total = 0;

        if (data == null || row < 0 || row >= data.length
                || data[row] == null) {
            return 0;
        }

        for (int c = 0; c < data[row].length; c++) {

            total += data[row][c];

        }

        return total;
    }

    /*
     * Calculates the total sales for a specific
     * column across all departments.
     */
    public static double getColumnTotal(double[][] data, int col) {

        double total = 0;

        if (data == null || col < 0) {
            return 0;
        }

        for (int r = 0; r < data.length; r++) {

            if (data[r] != null && col < data[r].length) {

                total += data[r][col];

            }
        }

        return total;
    }

    /*
     * Finds and returns the highest sale in
     * a specific department.
     */
    public static double getHighestInRow(double[][] data, int row) {

        if (data == null || row < 0 || row >= data.length
                || data[row] == null || data[row].length == 0) {
            return 0;
        }

        double highest = data[row][0];

        for (int c = 1; c < data[row].length; c++) {

            if (data[row][c] > highest) {

                highest = data[row][c];

            }
        }

        return highest;
    }

    /*
     * Finds and returns the lowest sale in
     * a specific department.
     */
    public static double getLowestInRow(double[][] data, int row) {

        if (data == null || row < 0 || row >= data.length
                || data[row] == null || data[row].length == 0) {
            return 0;
        }

        double lowest = data[row][0];

        for (int c = 1; c < data[row].length; c++) {

            if (data[row][c] < lowest) {

                lowest = data[row][c];

            }
        }

        return lowest;
    }

    /*
     * Finds and returns the highest sale across
     * all departments in the entire array.
     */
    public static double getHighestInArray(double[][] data) {

        if (data == null) {
            return 0;
        }

        double highest = 0;
        boolean found = false;

        for (int r = 0; r < data.length; r++) {

            if (data[r] != null) {

                for (int c = 0; c < data[r].length; c++) {

                    if (!found || data[r][c] > highest) {

                        highest = data[r][c];
                        found = true;

                    }
                }
            }
        }

        return highest;
    }

    /*
     * Finds and returns the lowest sale across
     * all departments in the entire array.
     */
    public static double getLowestInArray(double[][] data) {

        if (data == null) {
            return 0;
        }

        double lowest = 0;
        boolean found = false;

        for (int r = 0; r < data.length; r++) {

            if (data[r] != null) {

                for (int c = 0; c < data[r].length; c++) {

                    if (!found || data[r][c] < lowest) {

                        lowest = data[r][c];
                        found = true;

                    }
                }
            }
        }

        return lowest;
    }

}
