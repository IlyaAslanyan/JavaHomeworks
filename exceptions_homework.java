import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    // Scanner-ը օգտագործվում է օգտատիրոջից տվյալներ կարդալու համար։
    static Scanner sc = new Scanner(System.in);


    // =====================================================
    // TASK 1
    // Կարդալ integer և տպել դրա հակադարձ թիվը։
    // Եթե թիվը 0 է, առաջացնել ArithmeticException։
    // =====================================================

    static void task1() {

        try {
            System.out.print("Enter an integer: ");
            int number = Integer.parseInt(sc.nextLine());

            if (number == 0) {
                throw new ArithmeticException(
                    "Cannot calculate reciprocal of zero!"
                );
            }

            // 1.0-ն ապահովում է double արդյունք։
            double reciprocal = 1.0 / number;

            System.out.println("Reciprocal: " + reciprocal);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Error: Integer expected!");
        }
    }


    // =====================================================
    // TASK 2
    // Կարդալ integer-ների զանգված և հաշվել տարրերի գումարը։
    // Եթե մուտքը integer չէ, առաջացնել exception։
    // =====================================================

    static void task2() {

        try {
            System.out.print("Enter array size: ");
            int n = Integer.parseInt(sc.nextLine());

            if (n < 0) {
                throw new IllegalArgumentException(
                    "Array size cannot be negative!"
                );
            }

            int[] arr = new int[n];
            int sum = 0;

            // Կարդում ենք զանգվածի բոլոր տարրերը։
            for (int i = 0; i < n; i++) {

                System.out.print("arr[" + i + "] = ");

                arr[i] = Integer.parseInt(sc.nextLine());

                sum += arr[i];
            }

            System.out.println("Sum: " + sum);

        } catch (NumberFormatException e) {
            System.out.println("Error: Integer expected!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // =====================================================
    // TASK 3
    // Կարդալ երկու թիվ և բաժանել առաջինը երկրորդին։
    // Եթե երկրորդ թիվը 0 է, առաջացնել exception։
    // =====================================================

    static void task3() {

        try {
            System.out.print("Enter first number: ");
            double a = Double.parseDouble(sc.nextLine());

            System.out.print("Enter second number: ");
            double b = Double.parseDouble(sc.nextLine());

            if (b == 0) {
                throw new ArithmeticException(
                    "Cannot divide by zero!"
                );
            }

            System.out.println("Result: " + (a / b));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number!");
        }
    }


    // =====================================================
    // TASK 4
    // Կարդալ ֆայլի անունը և արտածել դրա պարունակությունը։
    // Եթե ֆայլը չի բացվում, առաջացնել IOException։
    // =====================================================

    static void task4() {

        try {
            System.out.print("Enter file name: ");
            String filename = sc.nextLine();

            if (filename.isBlank()) {
                throw new IllegalArgumentException(
                    "File name cannot be empty!"
                );
            }

            // try-with-resources-ը ավտոմատ փակում է ֆայլը։
            try (BufferedReader reader =
                     new BufferedReader(new FileReader(filename))) {

                String line;

                System.out.println("\nFile contents:");

                // Կարդում ենք ֆայլը տող առ տող։
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }

        } catch (IOException e) {
            System.out.println(
                "Error: File does not exist or cannot be opened!"
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // =====================================================
    // TASK 5
    // Կարդալ integer և հաշվել քառակուսի արմատը։
    // Եթե թիվը սխալ է կամ բացասական՝ Invalid number։
    // Բոլոր դեպքերում վերջում տպել Good bye։
    // =====================================================

    static void task5() {

        try {
            System.out.print("Enter an integer: ");

            int number = Integer.parseInt(sc.nextLine());

            if (number < 0) {
                throw new IllegalArgumentException(
                    "Negative number!"
                );
            }

            System.out.println(
                "Square root: " + Math.sqrt(number)
            );

        } catch (Exception e) {
            System.out.println("Invalid number");

        } finally {
            // finally-ը կատարվում է անկախ նրանից՝
            // exception առաջացել է, թե ոչ։
            System.out.println("Good bye");
        }
    }


    // =====================================================
    // TASK 6
    // Ստեղծել երեք սեփական Exception դասեր։
    // Մեկ մեթոդը կարող է առաջացնել երեքն էլ։
    // =====================================================

    static class FirstException extends Exception {
        public FirstException() {
            super("First exception occurred!");
        }
    }

    static class SecondException extends Exception {
        public SecondException() {
            super("Second exception occurred!");
        }
    }

    static class ThirdException extends Exception {
        public ThirdException() {
            super("Third exception occurred!");
        }
    }


    static void testExceptions(int number)
            throws FirstException, SecondException, ThirdException {

        if (number == 1) {
            throw new FirstException();
        }

        if (number == 2) {
            throw new SecondException();
        }

        if (number == 3) {
            throw new ThirdException();
        }

        System.out.println("No exception occurred!");
    }


    static void task6() {

        try {
            System.out.print("Enter 1, 2 or 3: ");

            int number = Integer.parseInt(sc.nextLine());

            // Կանչում ենք մեթոդը, որը կարող է առաջացնել
            // երեք տարբեր տեսակի Exception։
            testExceptions(number);

        } catch (Exception e) {
            // Միայն մեկ catch՝ երեք Exception-ների համար։
            System.out.println("Caught: " + e.getMessage());
        }
    }


    // =====================================================
    // TASK 7
    // Կարդալ տարիքը։
    // Եթե տարիքը փոքր է 0-ից կամ մեծ է 120-ից՝ Exception։
    // =====================================================

    static void task7() {

        try {
            System.out.print("Enter your age: ");

            int age = Integer.parseInt(sc.nextLine());

            if (age < 0 || age > 120) {
                throw new IllegalArgumentException(
                    "Age must be between 0 and 120!"
                );
            }

            System.out.println("Your age: " + age);

        } catch (NumberFormatException e) {
            System.out.println("Error: Integer expected!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // =====================================================
    // TASK 8
    // Կարդալ String և ստուգել՝ արդյոք այն վավեր email է։
    // Եթե վավեր չէ, առաջացնել exception։
    // =====================================================

    static void task8() {

        try {
            System.out.print("Enter your email: ");

            String email = sc.nextLine();

            // Regex՝ email հասցեի պարզ ստուգման համար։
            String regex =
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

            if (!email.matches(regex)) {
                throw new IllegalArgumentException(
                    "Invalid email address!"
                );
            }

            System.out.println("Valid email address!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // =====================================================
    // TASK 9
    // Երկու integer-ի քանորդ։
    // Երկրորդ թիվը պետք է լինի դրական։
    // =====================================================

    static void task9() {

        try {
            System.out.print("Enter first integer: ");
            int a = Integer.parseInt(sc.nextLine());

            System.out.print("Enter second integer: ");
            int b = Integer.parseInt(sc.nextLine());

            if (b <= 0) {
                throw new ArithmeticException(
                    "Second number must be positive!"
                );
            }

            int quotient = a / b;

            System.out.println("Quotient: " + quotient);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Error: Integer expected!");
        }
    }


    // =====================================================
    // TASK 10
    // Ֆայլում բառերի քանակի հաշվում։
    // =====================================================

    static void task10() {

        try {
            System.out.print("Enter file name: ");
            String filename = sc.nextLine();

            if (filename.isBlank()) {
                throw new IllegalArgumentException(
                    "File name cannot be empty!"
                );
            }

            int wordCount = 0;

            // try-with-resources-ը ավտոմատ փակում է ֆայլը։
            try (BufferedReader reader =
                     new BufferedReader(new FileReader(filename))) {

                String line;

                while ((line = reader.readLine()) != null) {

                    // Հեռացնում ենք ավելորդ բացատները։
                    String trimmed = line.trim();

                    if (!trimmed.isEmpty()) {

                        // Բաժանում ենք տողը բառերի։
                        String[] words = trimmed.split("\\s+");

                        wordCount += words.length;
                    }
                }
            }

            System.out.println("Number of words: " + wordCount);

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // =====================================================
    // TASK 11
    // String-ի երեք գործողություն։
    // 1. Uppercase
    // 2. Reverse
    // 3. Count vowels
    // =====================================================

    static void task11() {

        try {
            System.out.print("Enter a string: ");

            String input = sc.nextLine();

            // Ստուգում ենք null-ը։
            if (input == null) {
                throw new NullPointerException(
                    "Input cannot be null!"
                );
            }

            // Ստուգում ենք դատարկ String-ը։
            if (input.isEmpty()) {
                throw new IllegalArgumentException(
                    "Input cannot be empty!"
                );
            }

            // 1. Փոխակերպում ենք մեծատառերի։
            String uppercase = input.toUpperCase();

            // 2. Շրջում ենք String-ը։
            String reversed = new StringBuilder(input)
                    .reverse()
                    .toString();

            // 3. Հաշվում ենք ձայնավորների քանակը։
            int vowelCount = 0;

            for (int i = 0; i < input.length(); i++) {

                char ch = Character.toLowerCase(input.charAt(i));

                if (ch == 'a' || ch == 'e' ||
                    ch == 'i' || ch == 'o' ||
                    ch == 'u') {

                    vowelCount++;
                }
            }

            System.out.println("Uppercase: " + uppercase);
            System.out.println("Reversed: " + reversed);
            System.out.println("Vowels: " + vowelCount);

        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }


    // =====================================================
    // MAIN METHOD
    // Ծրագրի հիմնական մուտքի կետը։
    // Menu-ի միջոցով ընտրում ենք առաջադրանքը։
    // =====================================================

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=================================");
            System.out.println("      JAVA EXCEPTION TASKS       ");
            System.out.println("=================================");

            System.out.println("1. Integer Reciprocal");
            System.out.println("2. Sum of Array Elements");
            System.out.println("3. Division of Two Numbers");
            System.out.println("4. Read File Contents");
            System.out.println("5. Square Root (try-catch-finally)");
            System.out.println("6. Three Custom Exceptions");
            System.out.println("7. Validate Age");
            System.out.println("8. Validate Email");
            System.out.println("9. Quotient of Two Integers");
            System.out.println("10. Count Words in File");
            System.out.println("11. String Operations");
            System.out.println("0. Exit");

            System.out.println("=================================");

            System.out.print("Choose task: ");

            String input = sc.nextLine();

            try {
                int choice = Integer.parseInt(input);

                switch (choice) {

                    case 1:
                        task1();
                        break;

                    case 2:
                        task2();
                        break;

                    case 3:
                        task3();
                        break;

                    case 4:
                        task4();
                        break;

                    case 5:
                        task5();
                        break;

                    case 6:
                        task6();
                        break;

                    case 7:
                        task7();
                        break;

                    case 8:
                        task8();
                        break;

                    case 9:
                        task9();
                        break;

                    case 10:
                        task10();
                        break;

                    case 11:
                        task11();
                        break;

                    case 0:
                        System.out.println("Good bye!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter an integer!");
            }
        }
    }
}
