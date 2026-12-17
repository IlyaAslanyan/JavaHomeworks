import java.util.Scanner;


/** 7. Accepts ages from 0 through 120 inclusive. */
public class AgeCheck {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter your age:");
            int age = Integer.parseInt(input.nextLine().trim());
            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Age must be between 0 and 120.");
            }
            System.out.println("Age: " + age);
        } catch (java.util.NoSuchElementException ex) {
            System.out.println("Error: Missing input.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
