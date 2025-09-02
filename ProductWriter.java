import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductWriter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> products = new ArrayList<>();
        boolean done = false;

        System.out.println("=== Product Data Entry ===");

        do {
            String id = SafeInput.getNonZeroLenString(in, "Enter Product ID");
            String name = SafeInput.getNonZeroLenString(in, "Enter Product Name");
            String description = SafeInput.getNonZeroLenString(in, "Enter Product Description");
            double cost = SafeInput.getDouble(in, "Enter Product Cost");

            // Build CSV record
            String record = id + ", " + name + ", " + description + ", " + cost;
            products.add(record);

            done = !SafeInput.getYNConfirm(in, "Do you want to enter another product?");
        } while (!done);

        String fileName = SafeInput.getNonZeroLenString(in, "Enter output file name (e.g. ProductTestData.txt)");
        Path file = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (String product : products) {
                writer.write(product);
                writer.newLine();
            }
            System.out.println("✅ Product data saved to " + file.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Error writing file: " + e.getMessage());
        }
    }
}
