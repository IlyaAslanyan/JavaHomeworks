import java.util.Scanner;


/** 2. Reads integers from one line and prints their sum. */
public class ArraySum {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter integers separated by spaces:");
            String[] tokens = input.nextLine().trim().split("\\s+");
            int[] numbers = new int[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                numbers[i] = Integer.parseInt(tokens[i]);
            }
            long sum = 0;
            for (int number : numbers) {
                sum += number;
            }
            System.out.println("Sum: " + sum);
        } catch (java.util.NoSuchElementException ex) {
            System.out.println("Error: Missing input.");
        } catch (NumberFormatException ex) {
            System.out.println("Error: Enter only integers separated by spaces.");
        }
    }
}
