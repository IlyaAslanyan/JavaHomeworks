import java.util.Scanner;
import java.util.Locale;

/** 11. Uppercases and reverses the original input and counts English vowels. */
public class StringOperations {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter text:");
            String text = input.hasNextLine() ? input.nextLine() : null;
            process(text);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    /**
     * Prints three independent results for the same input.
     * @param text input line
     * @throws IllegalArgumentException for null, empty or blank input
     */
    public static void process(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Input is null. Please provide text.");
        }
        if (text.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty or blank.");
        }
        String upper = text.toUpperCase(Locale.ROOT);
        String reversed = new StringBuilder(text).reverse().toString();
        int vowels = 0;
        for (int i = 0; i < text.length(); i++) {
            if ("aeiouAEIOU".indexOf(text.charAt(i)) >= 0) {
                vowels++;
            }
        }
        System.out.println("Uppercase: " + upper);
        System.out.println("Reversed: " + reversed);
        System.out.println("Vowels: " + vowels);
    }
}
