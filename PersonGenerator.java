import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> people = new ArrayList<>();
        boolean done = false;

        System.out.println("=== Person Data Entry ===");

        do {
            String id = SafeInput.getNonZeroLenString(in, "Enter ID");
            String firstName = SafeInput.getNonZeroLenString(in, "Enter First Name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter Last Name");
            String title = SafeInput.getNonZeroLenString(in, "Enter Title (Mr., Mrs., Ms., Dr., etc.)");
            int yob = SafeInput.getRangedInt(in, "Enter Year of Birth", 1000, 3000);

            String record = id + ", " + firstName + ", " + lastName + ", " + title + ", " + yob;
            people.add(record);

            done = !SafeInput.getYNConfirm(in, "Do you want to enter another person?");
        } while (!done);

        String fileName = SafeInput.getNonZeroLenString(in, "Enter output file name (e.g. PersonTestData.txt)");
        Path file = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (String person : people) {
                writer.write(person);
                writer.newLine();
            }
            System.out.println("✅ Data saved successfully to " + file.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Error writing file: " + e.getMessage());
        }
    }
}
