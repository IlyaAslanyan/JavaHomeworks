/** 6. Handles three checked exception types with one catch clause. */
public class MultiCatch {
    /**
     * Runs this exercise and reports errors to the console.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        for (int choice = 1; choice <= 3; choice++) {
            try {
                demonstrate(choice);
            } catch (FirstException | SecondException | ThirdException ex) {
                System.out.println("Caught: " + ex.getClass().getSimpleName());
            }
        }
    }

    /** Signals the first case. */
    static class FirstException extends Exception {
        private static final long serialVersionUID = 1L;
    }

    /** Signals the second case. */
    static class SecondException extends Exception {
        private static final long serialVersionUID = 1L;
    }

    /** Signals the third case. */
    static class ThirdException extends Exception {
        private static final long serialVersionUID = 1L;
    }

    /**
     * Throws one exception per call. Other choices return normally.
     * @param choice case to demonstrate
     * @throws FirstException for case 1
     * @throws SecondException for case 2
     * @throws ThirdException for case 3
     */
    static void demonstrate(int choice) throws FirstException, SecondException, ThirdException {
        if (choice == 1) {
            throw new FirstException();
        }
        if (choice == 2) {
            throw new SecondException();
        }
        if (choice == 3) {
            throw new ThirdException();
        }
    }
}
