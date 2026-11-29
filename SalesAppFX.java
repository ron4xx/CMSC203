
/*
 * Class: CMSC203
 * Instructor: [Instructor Name]
 * Description: JavaFX graphical interface for the
 * Store Sales Data Processor.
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

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.io.IOException;

public class SalesAppFX extends Application {

    private TextField tfInputFile;
    private TextField tfOutputFile;
    private TextArea taOutput;

    private double[][] currentData;

    /*
     * Creates the JavaFX window, text fields, buttons,
     * and output area for the sales processor.
     */
    @Override
    public void start(Stage primaryStage) {

        tfInputFile = new TextField("salesdata.txt");
        tfOutputFile = new TextField("sales_summary.txt");

        taOutput = new TextArea();
        taOutput.setEditable(false);
        taOutput.setWrapText(true);

        Button btnLoad = new Button("Load & Process");
        Button btnSave = new Button("Save Summary");

        GridPane topPane = new GridPane();

        topPane.setHgap(10);
        topPane.setVgap(10);

        topPane.add(new Label("Input File:"), 0, 0);
        topPane.add(tfInputFile, 1, 0);

        topPane.add(new Label("Output File:"), 0, 1);
        topPane.add(tfOutputFile, 1, 1);

        HBox buttons = new HBox(10, btnLoad, btnSave);

        VBox root = new VBox(10, topPane, buttons, taOutput);

        root.setPadding(new Insets(10));

        btnLoad.setOnAction(e -> handleLoad());
        btnSave.setOnAction(e -> handleSave());

        primaryStage.setTitle("Store Sales Data Processor");
        primaryStage.setScene(new Scene(root, 650, 500));
        primaryStage.show();
    }

    /*
     * Reads the input file, calculates sales statistics,
     * and displays the results in the text area.
     */
    private void handleLoad() {

        String inFile = tfInputFile.getText().trim();

        taOutput.clear();
        currentData = null;

        if (inFile.isEmpty()) {
            taOutput.appendText("Please enter an input filename.\n");
            return;
        }

        try {

            currentData = SalesFileIO.readSalesData(inFile);

            if (currentData.length == 0) {
                taOutput.appendText("No sales data found.\n");
                currentData = null;
                return;
            }

            taOutput.appendText("Data loaded from " + inFile + "\n\n");

            taOutput.appendText(String.format(
                    "Total sales: %.2f%n",
                    SalesDataUtility.getTotal(currentData)));

            taOutput.appendText(String.format(
                    "Average sale: %.2f%n",
                    SalesDataUtility.getAverage(currentData)));

            taOutput.appendText(String.format(
                    "Highest sale: %.2f%n",
                    SalesDataUtility.getHighestInArray(currentData)));

            taOutput.appendText(String.format(
                    "Lowest sale: %.2f%n%n",
                    SalesDataUtility.getLowestInArray(currentData)));

            // Display department totals and statistics.
            taOutput.appendText("Department Statistics:\n");

            for (int r = 0; r < currentData.length; r++) {

                taOutput.appendText(String.format(
                        "Row %d total: %.2f%n",
                        r, SalesDataUtility.getRowTotal(currentData, r)));

                taOutput.appendText(String.format(
                        "Row %d highest: %.2f%n",
                        r, SalesDataUtility.getHighestInRow(currentData, r)));

                taOutput.appendText(String.format(
                        "Row %d lowest: %.2f%n",
                        r, SalesDataUtility.getLowestInRow(currentData, r)));
            }

            // Find the longest row.
            int maxColumns = 0;

            for (int r = 0; r < currentData.length; r++) {

                if (currentData[r].length > maxColumns) {
                    maxColumns = currentData[r].length;
                }
            }

            // Display column totals.
            taOutput.appendText("\nDaily Sales Totals:\n");

            for (int c = 0; c < maxColumns; c++) {

                taOutput.appendText(String.format(
                        "Column %d total: %.2f%n",
                        c, SalesDataUtility.getColumnTotal(currentData, c)));
            }

        } catch (FileNotFoundException ex) {

            taOutput.appendText("ERROR: Input file not found.\n");

        } catch (NumberFormatException ex) {

            taOutput.appendText("ERROR: Invalid number in data file.\n");
        }
    }

    /*
     * Writes the calculated sales summary to the
     * output file specified by the user.
     */
    private void handleSave() {

        if (currentData == null) {
            taOutput.appendText("\nNo data loaded. Load data first.\n");
            return;
        }

        String outFile = tfOutputFile.getText().trim();

        if (outFile.isEmpty()) {
            taOutput.appendText("\nPlease enter an output filename.\n");
            return;
        }

        try {

            SalesFileIO.writeSummary(outFile, currentData);

            taOutput.appendText(
                    "\nSummary successfully written to " + outFile + "\n");

        } catch (IOException ex) {

            taOutput.appendText(
                    "\nERROR writing summary: " + ex.getMessage() + "\n");
        }
    }

    /*
     * Launches the JavaFX application.
     */
    public static void main(String[] args) {

        launch(args);
    }
}
