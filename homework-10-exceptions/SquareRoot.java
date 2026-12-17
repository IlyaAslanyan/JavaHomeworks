import java.util.Scanner;


/** 5. Always prints a farewell after attempting the square root. */
public class SquareRoot {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer:");
        try {
            int n = Integer.parseInt(input.nextLine().trim());
            if (n < 0) {
                throw new IllegalArgumentException("Negative number");
            }
            System.out.println(Math.sqrt(n));
        } catch (IllegalArgumentException | java.util.NoSuchElementException ex) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Good bye");
        }
    }
}
