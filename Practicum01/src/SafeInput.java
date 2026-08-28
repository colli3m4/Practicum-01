import java.util.Scanner;

public class SafeInput {

    public static String getNonEmptyString(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = in.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be blank. Please try again.");
        }
    }

    public static int getIntInRange(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String value = in.nextLine().trim();
            try {
                int number = Integer.parseInt(value);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException ignored) {
                // The message below explains the required input.
            }
            System.out.printf("Enter a whole number from %d through %d.%n", min, max);
        }
    }

    public static boolean getYesNo(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = in.nextLine().trim().toLowerCase();
            if (value.equals("y") || value.equals("yes")) {
                return true;
            }
            if (value.equals("n") || value.equals("no")) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }
}
