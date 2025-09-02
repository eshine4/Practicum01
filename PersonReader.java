import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class PersonReader {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        JFileChooser chooser = new JFileChooser(".");
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            Path file = chooser.getSelectedFile().toPath();

            System.out.printf("%-8s %-12s %-12s %-8s %-6s%n", "ID#", "Firstname", "Lastname", "Title", "YOB");
            System.out.println("==============================================================");

            try (BufferedReader reader = Files.newBufferedReader(file)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] fields = line.split(",\\s*");
                    if (fields.length == 5) {
                        System.out.printf("%-8s %-12s %-12s %-8s %-6s%n",
                                fields[0], fields[1], fields[2], fields[3], fields[4]);
                    }
                }
            } catch (IOException e) {
                System.out.println("❌ Error reading file: " + e.getMessage());
            }
        } else {
            System.out.println("❌ No file selected.");
        }
    }
}
