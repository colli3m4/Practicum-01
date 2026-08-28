import javax.swing.JFileChooser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Scanner;

public class ProductReader {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        File productFile = chooseProductFile(in);

        if (productFile == null) {
            System.out.println("No file selected. Program ended.");
            return;
        }

        try {
            displayProducts(productFile);
        } catch (IOException e) {
            System.err.println("Could not read the file: " + e.getMessage());
        }
    }

    private static File chooseProductFile(Scanner in) {
        while (true) {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Select a Product file");
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                return chooser.getSelectedFile();
            }

            if (!SafeInput.getYesNo(in, "No file selected. Try again? (Y/N): ")) {
                return null;
            }
        }
    }

    private static void displayProducts(File productFile) throws IOException {
        List<String> lines = Files.readAllLines(productFile.toPath());
        String format = "%-10s %-15s %-30s %10s%n";

        System.out.println("\nProducts in " + productFile.getName());
        System.out.printf(format, "ID#", "Name", "Description", "Cost");
        System.out.println("==============================================================");

        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }

            String[] fields = line.split(",", -1);
            if (fields.length != 4) {
                System.err.println("Skipping invalid record: " + line);
                continue;
            }

            try {
                double cost = Double.parseDouble(fields[3].trim());
                System.out.printf(format,
                        fields[0].trim(),
                        fields[1].trim(),
                        fields[2].trim(),
                        String.format("$%,.2f", cost));
            } catch (NumberFormatException e) {
                System.err.println("Skipping record with invalid cost: " + line);
            }
        }
    }
}
