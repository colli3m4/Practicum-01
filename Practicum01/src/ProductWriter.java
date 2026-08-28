import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ProductWriter {
    public static void main(String[] args) {
        List<String> products = List.of(
                "000001, Pipeweed, Long Bottom Leaf, 600.0",
                "000002, Lembas, Elven Wayfare Bread, 200.0",
                "000003, Wine, Woodland Elf Wine, 400.0",
                "000004, Mushrooms, Farmer Took’s Finest, 125.0",
                "000005, Mithril, Enchanted Dwarven Armor, 3000.0"
        );

        Path outputFile = Path.of("ProductTestData.txt");

        try {
            Files.write(outputFile, products);
            System.out.println("Created " + outputFile.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Could not write the file: " + e.getMessage());
        }
    }
}
