import java.util.Scanner;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Paths;

/** 10. Counts whitespace-separated words in a UTF-8 file. */
public class WordCount {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter a text file path without quotes:");
            String path = input.nextLine();
            try (BufferedReader reader = Files.newBufferedReader(Paths.get(path), StandardCharsets.UTF_8)) {
                long words = 0;
                String line;
                while ((line = reader.readLine()) != null) {
                    String trimmed = line.trim();
                    if (!trimmed.isEmpty()) {
                        words += trimmed.split("\\s+").length;
                    }
                }
                System.out.println("Words: " + words);
            }
        } catch (java.util.NoSuchElementException ex) {
            System.out.println("Error: Missing input.");
        } catch (IOException | InvalidPathException | SecurityException ex) {
            System.out.println("Error: Cannot open or read the file: " + ex.getMessage());
        }
    }
}
