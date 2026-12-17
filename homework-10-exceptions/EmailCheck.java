import java.util.Scanner;


/** 8. Checks common ASCII email syntax without contacting a mail server. */
public class EmailCheck {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter an email address:");
            String email = input.nextLine();
            String part = "[A-Za-z0-9_%+~-]+";
            String label = "[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?";
            String pattern = part + "(?:\\." + part + ")*@" + label
                    + "(?:\\." + label + ")*\\.[A-Za-z]{2,63}";
            if (email.length() > 254 || email.indexOf('@') > 64 || !email.matches(pattern)) {
                throw new IllegalArgumentException("Invalid email address. Example: user@example.com");
            }
            System.out.println("Valid email address");
        } catch (java.util.NoSuchElementException ex) {
            System.out.println("Error: Missing input.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
