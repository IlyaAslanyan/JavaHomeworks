import java.util.Scanner;


/** 1. Prints the reciprocal of an integer. */
public class Reciprocal {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter an integer:");
            int n = Integer.parseInt(input.nextLine().trim());
            if (n == 0) {
                throw new ArithmeticException("Zero has no reciprocal.");
            }
            System.out.println(1.0 / n);
        } catch (java.util.NoSuchElementException ex) {
            System.out.println("Error: Missing input.");
        } catch (ArithmeticException | NumberFormatException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
