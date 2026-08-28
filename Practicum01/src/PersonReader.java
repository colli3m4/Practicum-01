import javax.swing.JFileChooser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Scanner;



public class PersonReader {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        File personFile = choosePersonFile(in);

        if (personFile == null) {
            System.out.println("No file selected. Program ended.");
            return;
        }

        try {
            displayPeople(personFile);
        } catch (IOException e) {
            System.err.println("Could not read the file: " + e.getMessage());
        }
    }

    private static File choosePersonFile(Scanner in) {
        while (true) {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Select a Person file");
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                return chooser.getSelectedFile();
            }

            if (!SafeInput.getYesNo(in, "No file selected. Try again? (Y/N): ")) {
                return null;
            }
        }
    }

    private static void displayPeople(File personFile) throws IOException {
        List<String> lines = Files.readAllLines(personFile.toPath());

        System.out.println("\nPeople in " + personFile.getName());
        String format = "%-12s %-15s %-15s %-10s %-5s%n";
        System.out.printf(format, "ID#", "Firstname", "Lastname", "Title", "YOB");
        System.out.println("===============================================");

        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }

            String[] fields = line.split(",", -1);
            if (fields.length != 5) {
                System.err.println("Skipping invalid record: " + line);
                continue;
            }

            System.out.printf(format,
                    fields[0].trim(),
                    fields[1].trim(),
                    fields[2].trim(),
                    fields[3].trim(),
                    fields[4].trim());
        }
    }
}
