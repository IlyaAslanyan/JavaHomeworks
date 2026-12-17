import java.util.Locale;
import java.util.Scanner;

/** String and StringBuilder exercises. Inputs are non-null unless stated otherwise. */
public class StringUtil {

    /**
     * Runs the worksheet examples and reads one line for exercise 6.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        String line = "We are living in an yellow submarine. We don't  have anything";
        System.out.println("1. Concatenation");
        System.out.println(concatenate("hello", "world"));
        System.out.println(concatenate(1, 2, "hello"));
        System.out.println(concatenate("1", 2, "hello"));
        System.out.println(concatenate("hello", 1, 2, "world"));

        System.out.println("2. Words on separate lines");
        printWords("We are living in");
        System.out.println("3. " + reverse("sample"));
        System.out.println("4. " + countSubString(line, "in"));
        System.out.println("5. " + upperCase("hello world"));
        System.out.println(upperCase(new StringBuilder("hello world")));

        System.out.println("6. Enter a line (for example, Armenia):");
        readAndPrintLine(new Scanner(System.in));

        System.out.println("7. " + removeA(line));
        System.out.println(removeA(new StringBuilder(line)));
        System.out.println("8. " + replaceA(line));
        System.out.println("9. " + longestWord(line));
        System.out.println("10. " + firstIndex(line, "a"));
        System.out.println("11. Prefix through index 5");
        printSubLine(line, 5);
        printSubLine(new StringBuilder(line), 5);
        System.out.println("12. " + isNotEmpty("Java"));
        System.out.println(isNotEmpty(""));
        System.out.println(isNotEmpty(null));
        System.out.println("13. " + longestPart(
                "We, are, living, in an, yellow, submarine, We don't,  have anything"));
    }

    /**
     * Joins two strings without a separator.
     * @param first starting text
     * @param second ending text
     * @return the combined text
     */
    public static String concatenate(String first, String second) {
        return first + second;
    }

    /**
     * Adds the two integers before concatenation.
     * @param a first integer
     * @param b second integer
     * @param end ending text
     * @return the sum followed by the text
     */
    public static String concatenate(int a, int b, String end) {
        return a + b + end;
    }

    /**
     * Places a number between two strings.
     * @param start starting text
     * @param number integer to append
     * @param end ending text
     * @return the three values joined in order
     */
    public static String concatenate(String start, int number, String end) {
        return start + number + end;
    }

    /**
     * Appends both numbers separately because the first operand is a string.
     * @param start starting text
     * @param a first number
     * @param b second number
     * @param end ending text
     * @return the four values joined in order
     */
    public static String concatenate(String start, int a, int b, String end) {
        return start + a + b + end;
    }

    /**
     * Prints the text with a newline in place of each space.
     * @param line text to print
     */
    public static void printWords(String line) {
        System.out.println(line.replace(' ', '\n'));
    }

    /**
     * Reverses the input text.
     * @param line source text
     * @return the reversed text
     */
    public static String reverse(String line) {
        return new StringBuilder(line).reverse().toString();
    }

    /**
     * Counts non-overlapping, case-sensitive occurrences.
     * @param line text to search
     * @param token literal substring to find
     * @return the match count, or zero for an empty token
     */
    public static int countSubString(String line, String token) {
        if (token.isEmpty()) {
            return 0;
        }
        int count = 0;
        int index = line.indexOf(token);
        while (index != -1) {
            count++;
            index = line.indexOf(token, index + token.length());
        }
        return count;
    }

    /**
     * Converts a string to uppercase.
     * @param line original text
     * @return uppercase text using the root locale
     */
    public static String upperCase(String line) {
        return line.toUpperCase(Locale.ROOT);
    }

    /**
     * Converts each character to uppercase in place.
     * @param line builder to modify
     * @return the same builder after conversion
     */
    public static StringBuilder upperCase(StringBuilder line) {
        for (int i = 0; i < line.length(); i++) {
            line.setCharAt(i, Character.toUpperCase(line.charAt(i)));
        }
        return line;
    }

    /**
     * Reads one line and prints exactly 20 characters, padding or cutting on the right.
     * Prints nothing if the input has ended.
     * @param input open scanner owned by the caller
     */
    public static void readAndPrintLine(Scanner input) {
        if (!input.hasNextLine()) {
            return;
        }
        StringBuilder line = new StringBuilder(input.nextLine());
        while (line.length() < 20) {
            line.append('*');
        }
        System.out.println(line.substring(0, 20));
    }

    /**
     * Removes every lowercase a.
     * @param line source text
     * @return the text without lowercase a
     */
    public static String removeA(String line) {
        return line.replace("a", "");
    }

    /**
     * Deletes lowercase a characters from right to left, including adjacent ones.
     * @param line builder to modify
     * @return the modified builder
     */
    public static StringBuilder removeA(StringBuilder line) {
        for (int i = line.length() - 1; i >= 0; i--) {
            if (line.charAt(i) == 'a') {
                line.deleteCharAt(i);
            }
        }
        return line;
    }

    /**
     * Replaces every lowercase a with an asterisk.
     * @param line source text
     * @return the modified text
     */
    public static String replaceA(String line) {
        return line.replace('a', '*');
    }

    /**
     * Compares words after removing punctuation from their edges.
     * @param line whitespace-separated words
     * @return the first longest word, or an empty string if none exists
     */
    public static String longestWord(String line) {
        String longest = "";
        for (String word : line.split("\\s+")) {
            word = word.replaceAll("^\\p{P}+|\\p{P}+$", "");
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    /**
     * Finds the first occurrence of the requested text.
     * @param line text to search
     * @param c character or substring to find
     * @return the zero-based index, or -1 if absent
     */
    public static int firstIndex(String line, String c) {
        return line.indexOf(c);
    }

    /**
     * Prints characters from index zero through n, inclusive.
     * @param line source text
     * @param n last index to print
     * @throws IndexOutOfBoundsException if n is not a valid index
     */
    public static void printSubLine(String line, int n) {
        if (n < 0 || n >= line.length()) {
            throw new IndexOutOfBoundsException("Invalid index: " + n);
        }
        System.out.println(line.substring(0, n + 1));
    }

    /**
     * Prints characters from index zero through n without changing the builder.
     * @param line source builder
     * @param n last index to print (inclusive)
     * @throws IndexOutOfBoundsException if n is not a valid index
     */
    public static void printSubLine(StringBuilder line, int n) {
        if (n < 0 || n >= line.length()) {
            throw new IndexOutOfBoundsException("Invalid index: " + n);
        }
        System.out.println(line.substring(0, n + 1));
    }

    /**
     * Checks for a non-null string containing at least one character.
     * @param line text to check, possibly null
     * @return true for nonempty text, including whitespace
     */
    public static boolean isNotEmpty(String line) {
        return line != null && !line.isEmpty();
    }

    /**
     * Compares comma-separated parts, keeping spaces inside each part.
     * @param line comma-separated text
     * @return the first longest trimmed part, or an empty string if none exists
     */
    public static String longestPart(String line) {
        String longest = "";
        for (String part : line.split(",")) {
            part = part.trim();
            if (part.length() > longest.length()) {
                longest = part;
            }
        }
        return longest;
    }
}
