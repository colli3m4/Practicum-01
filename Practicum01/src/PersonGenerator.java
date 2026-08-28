import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLOutput;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PersonGenerator {

    public static class Person {
        private final String id;
        private final String firstName;
        private final String lastName;
        private final String title;
        private final int yearOfBirth;


        public Person(String id, String firstName, String lastName, String title, int yearOfBirth) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.title = title;
            this.yearOfBirth = yearOfBirth;
        }

        public String toFileLine() {
            return String.join(", ", id, firstName, lastName, title,
                    Integer.toString(yearOfBirth));
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Person> people = new ArrayList<>();
        int currentYear = Year.now().getValue();

        System.out.println("Enter person records.");
        do {
            String id = SafeInput.getNonEmptyString(in, "ID: ");
            String firstName = SafeInput.getNonEmptyString(in, "First name: ");
            String lastName = SafeInput.getNonEmptyString(in, "Last name: ");
            String title = SafeInput.getNonEmptyString(in, "Title: ");
            int yearOfBirth = SafeInput.getIntInRange(
                    in, "Year of birth (0-" + currentYear + "): ", 0, currentYear);

            people.add(new Person(id, firstName, lastName, title, yearOfBirth));
            System.out.println("Complete person record added.");
        } while (SafeInput.getYesNo(in, "Enter another person? (Y/N): "));

        String fileName = SafeInput.getNonEmptyString(in, "Output filename: ");
        Path outputFile = Path.of(fileName);
        List<String> lines = new ArrayList<>();
//        lines.add(String.format("%-12s %-10s %-8s %-6s %4s", "ID#", "FirstN", "LasN", "T", "Y"));
        lines.addAll(people.stream().map(Person::toFileLine).toList());
        //String text = String.format("ID", "FirstN", "LasN", "T", "Y");
        try {
            Files.write(outputFile, lines);
            System.out.println("Created " + outputFile.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Could not write the file: " + e.getMessage());
        }
    }
}

