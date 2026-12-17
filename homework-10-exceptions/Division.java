import java.util.Scanner;


/** 3. Divides two real numbers. */
public class Division {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter the dividend:");
            double a = Double.parseDouble(input.nextLine().trim());
            System.out.println("Enter the divisor:");
            double b = Double.parseDouble(input.nextLine().trim());
            if (b == 0) {
                throw new ArithmeticException("Cannot divide by zero.");
            }
            System.out.println("Quotient: " + (a / b));
        } catch (java.util.NoSuchElementException ex) {
            System.out.println("Error: Missing input.");
        } catch (ArithmeticException | NumberFormatException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
