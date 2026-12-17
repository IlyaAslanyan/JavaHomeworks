import java.util.Scanner;


/** 9. Integer division with a positive divisor. */
public class IntegerQuotient {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter the dividend:");
            int a = Integer.parseInt(input.nextLine().trim());
            System.out.println("Enter the divisor:");
            int b = Integer.parseInt(input.nextLine().trim());
            if (b <= 0) {
                throw new ArithmeticException("The divisor must be positive.");
            }
            System.out.println("Quotient: " + (a / b));
        } catch (java.util.NoSuchElementException ex) {
            System.out.println("Error: Missing input.");
        } catch (ArithmeticException | NumberFormatException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
