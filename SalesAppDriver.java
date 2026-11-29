
/*
 * Class: CMSC203
 * Instructor: [Instructor Name]
 * Description: Console driver for the Store Sales
 * Data Processor application.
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

import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;

public class SalesAppDriver {

    /*
     * Main method asks the user for input and output
     * filenames, processes sales data, displays the
     * calculated statistics, and saves the summary.
     */
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("   STORE SALES DATA PROCESSOR");
        System.out.println("=================================");

        System.out.print("Enter input filename: ");
        String inputFile = keyboard.nextLine();

        System.out.print("Enter output filename: ");
        String outputFile = keyboard.nextLine();

        try {

            // Read the sales data from the input file.
            double[][] sales = SalesFileIO.readSalesData(inputFile);

            if (sales.length == 0) {
                System.out.println("No sales data found.");
                keyboard.close();
                return;
            }

            System.out.println("\n========== SALES SUMMARY ==========");

            // Display overall statistics.
            System.out.printf("Total sales: %.2f%n",
                    SalesDataUtility.getTotal(sales));

            System.out.printf("Average sale: %.2f%n",
                    SalesDataUtility.getAverage(sales));

            System.out.printf("Highest sale: %.2f%n",
                    SalesDataUtility.getHighestInArray(sales));

            System.out.printf("Lowest sale: %.2f%n",
                    SalesDataUtility.getLowestInArray(sales));

            // Display individual department totals.
            System.out.println("\nDepartment Totals:");

            for (int r = 0; r < sales.length; r++) {

                System.out.printf("Row %d total: %.2f%n",
                        r, SalesDataUtility.getRowTotal(sales, r));

            }

            // Find the maximum number of columns.
            int maxColumns = 0;

            for (int r = 0; r < sales.length; r++) {

                if (sales[r].length > maxColumns) {

                    maxColumns = sales[r].length;

                }
            }

            // Display individual column totals.
            System.out.println("\nDaily Sales Totals:");

            for (int c = 0; c < maxColumns; c++) {

                System.out.printf("Column %d total: %.2f%n",
                        c, SalesDataUtility.getColumnTotal(sales, c));

            }

            // Write the summary to the output file.
            SalesFileIO.writeSummary(outputFile, sales);

            System.out.println("\nSummary successfully saved to "
                    + outputFile);

            System.out.println("=================================");

        } catch (FileNotFoundException ex) {

            System.out.println("ERROR: Input file not found.");

        } catch (NumberFormatException ex) {

            System.out.println("ERROR: Invalid number in input file.");

        } catch (IOException ex) {

            System.out.println("ERROR: Problem writing output file.");
            System.out.println(ex.getMessage());

        }

        keyboard.close();
    }
}
