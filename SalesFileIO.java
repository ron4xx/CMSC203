
/*
 * Class: CMSC203
 * Instructor: [Instructor Name]
 * Description: Reads store sales data from an input
 * file and writes calculated sales summaries to an
 * output file.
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

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class SalesFileIO {

    /*
     * Reads sales data from a text file and stores
     * each line as a separate row in a ragged 2D array.
     */
    public static double[][] readSalesData(String filename)
            throws FileNotFoundException {

        ArrayList<double[]> rows = new ArrayList<double[]>();

        Scanner input = new Scanner(new File(filename));

        while (input.hasNextLine()) {

            String line = input.nextLine().trim();

            if (!line.isEmpty()) {

                String[] values = line.split("\\s+");

                double[] row = new double[values.length];

                for (int c = 0; c < values.length; c++) {

                    row[c] = Double.parseDouble(values[c]);

                }

                rows.add(row);
            }
        }

        input.close();

        double[][] data = new double[rows.size()][];

        for (int r = 0; r < rows.size(); r++) {

            data[r] = rows.get(r);

        }

        return data;
    }

    /*
     * Calculates sales statistics using SalesDataUtility
     * and writes the results into an output text file.
     */
    public static void writeSummary(String filename, double[][] data)
            throws IOException {

        BufferedWriter output = new BufferedWriter(
                new FileWriter(filename));

        output.write(String.format(Locale.US,
                "Total sales: %.2f",
                SalesDataUtility.getTotal(data)));
        output.newLine();

        output.write(String.format(Locale.US,
                "Average sale: %.2f",
                SalesDataUtility.getAverage(data)));
        output.newLine();

        output.write(String.format(Locale.US,
                "Highest sale: %.2f",
                SalesDataUtility.getHighestInArray(data)));
        output.newLine();

        output.write(String.format(Locale.US,
                "Lowest sale: %.2f",
                SalesDataUtility.getLowestInArray(data)));
        output.newLine();

        // Write the total and highest/lowest sale for each row.
        for (int r = 0; r < data.length; r++) {

            output.write(String.format(Locale.US,
                    "Row %d total: %.2f",
                    r, SalesDataUtility.getRowTotal(data, r)));
            output.newLine();

            output.write(String.format(Locale.US,
                    "Row %d highest: %.2f",
                    r, SalesDataUtility.getHighestInRow(data, r)));
            output.newLine();

            output.write(String.format(Locale.US,
                    "Row %d lowest: %.2f",
                    r, SalesDataUtility.getLowestInRow(data, r)));
            output.newLine();
        }

        // Find the longest row to determine the number
        // of columns that need to be processed.
        int maxColumns = 0;

        for (int r = 0; r < data.length; r++) {

            if (data[r] != null && data[r].length > maxColumns) {

                maxColumns = data[r].length;

            }
        }

        // Write the total for each column.
        for (int c = 0; c < maxColumns; c++) {

            output.write(String.format(Locale.US,
                    "Column %d total: %.2f",
                    c, SalesDataUtility.getColumnTotal(data, c)));
            output.newLine();
        }

        output.close();
    }
}
