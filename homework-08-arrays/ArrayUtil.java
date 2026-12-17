import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

/** Array exercises. All array arguments and matrix rows must be non-null. */
public class ArrayUtil {

    /**
     * Runs exercises 1 to 16. Enter a binary number at the prompt.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        System.out.println("1. Positive elements");
        printPositive(new int[]{-4, 3, 0, 8});
        System.out.println("2. Reverse order");
        printReverse(new short[]{2, 5, 7});
        System.out.println("3. Maximum");
        printMax(new long[]{-8, 5000000000L, 25});
        System.out.println("4. Minimum");
        printMin(new float[]{2.5f, -3.5f, 0.2f});

        int[] n = {1, 5, 6, 4, 7};
        int[] m = copy(n);
        System.out.println("5. Copy: " + Arrays.toString(m));
        int[] second = {7, 4, 2, 3, 5};
        int[] sum = add(n, second);
        System.out.println("6. Sum: " + Arrays.toString(sum));
        System.out.println("7. Count: " + count(new int[]{1, 5, 6, 4, 5}, 5));
        System.out.println("8. Unique triples");
        printTriples(new int[]{1, 5, 6, 4});
        sortDescending(m);
        System.out.println("9. Descending: " + Arrays.toString(m));
        int[] values = {1, 5, 6, 4, 9, 7, 1};
        System.out.println("10. Odds last: " + Arrays.toString(oddsLast(values)));
        double[] numbers = {1, 0, 6, 4, 9, 0, 0};
        System.out.println("11. Without zeros: " + Arrays.toString(removeZeros(numbers)));
        int[] sequence = {1, 5, 6, 4, 9, 0, 4, 7, 7, 9, 1};
        System.out.println("12. Longest run: " + Arrays.toString(longestRun(sequence)));

        System.out.println("13. Enter a binary number, for example 110011:");
        Scanner input = new Scanner(System.in);
        while (input.hasNextLine()) {
            String text = input.nextLine().trim();
            if (text.matches("[01]+")) {
                int[] bits = new int[text.length()];
                for (int i = 0; i < bits.length; i++) {
                    bits[i] = text.charAt(i) - '0';
                }
                System.out.println(toDecimal(bits));
                break;
            }
            System.out.println("Use only 0 and 1. Try again:");
        }

        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("14. Above the main diagonal");
        printAboveDiagonal(matrix);
        System.out.println("15. Transposed matrix");
        transpose(matrix);
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println("16. Even row sums");
        printEvenRows(new int[][]{{1, -1, 0, 0}, {2, -2, 1, -1}, {9, 7, 1, -17}});
        printEvenRows(new int[][]{{1, 2, 0, 0}, {2, -2, 1, -1}, {9, 7, 1, -17}});
    }

    /**
     * 1. Prints strictly positive elements in input order.
     * @param n integers to inspect
     */
    public static void printPositive(int[] n) {
        for (int value : n) {
            if (value > 0) {
                System.out.println(value);
            }
        }
    }

    /**
     * 2. Prints elements from last to first without changing the array.
     * @param s values to display
     */
    public static void printReverse(short[] s) {
        StringBuilder result = new StringBuilder();
        for (int i = s.length - 1; i >= 0; i--) {
            result.append(s[i]);
        }
        System.out.println(result);
    }

    /**
     * 3. Prints the largest element.
     * @param values nonempty array
     * @throws IllegalArgumentException if the array is empty
     */
    public static void printMax(long[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Empty array");
        }
        long max = values[0];
        for (long value : values) {
            if (value > max) {
                max = value;
            }
        }
        System.out.println(max);
    }

    /**
     * 4. Prints the smallest element.
     * @param f nonempty array of real numbers
     * @throws IllegalArgumentException if the array is empty
     */
    public static void printMin(float[] f) {
        if (f.length == 0) {
            throw new IllegalArgumentException("Empty array");
        }
        float min = f[0];
        for (float value : f) {
            if (value < min) {
                min = value;
            }
        }
        System.out.println(min);
    }

    /**
     * 5. Copies elements into a new array.
     * @param n original values
     * @return an independent copy
     */
    public static int[] copy(int[] n) {
        int[] m = new int[n.length];
        for (int i = 0; i < n.length; i++) {
            m[i] = n[i];
        }
        return m;
    }

    /**
     * 6. Adds corresponding elements using int arithmetic.
     * @param a first array
     * @param b second array
     * @return a new array of sums
     * @throws IllegalArgumentException if lengths differ
     */
    public static int[] add(int[] a, int[] b) {
        if (a.length != b.length) {
            throw new IllegalArgumentException("Lengths must match");
        }
        int[] result = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            result[i] = a[i] + b[i];
        }
        return result;
    }

    /**
     * 7. Counts occurrences of a number.
     * @param a input values
     * @param k number to find
     * @return number of matches
     */
    public static int count(int[] a, int k) {
        int matches = 0;
        for (int value : a) {
            if (value == k) {
                matches++;
            }
        }
        return matches;
    }

    /**
     * 8. Prints each unordered triple of values once using three distinct indices.
     * @param values original array, left unchanged
     */
    public static void printTriples(int[] values) {
        int[] a = copy(values);
        Arrays.sort(a);
        for (int i = 0; i < a.length - 2; i++) {
            if (i > 0 && a[i] == a[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < a.length - 1; j++) {
                if (j > i + 1 && a[j] == a[j - 1]) {
                    continue;
                }
                for (int k = j + 1; k < a.length; k++) {
                    if (k > j + 1 && a[k] == a[k - 1]) {
                        continue;
                    }
                    System.out.println("{" + a[i] + ", " + a[j] + ", " + a[k] + "}");
                }
            }
        }
    }

    /**
     * 9. Sorts in descending order by selecting the largest remaining value.
     * @param a array to modify
     */
    public static void sortDescending(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] > a[max]) {
                    max = j;
                }
            }
            int temp = a[i];
            a[i] = a[max];
            a[max] = temp;
        }
    }

    /**
     * 10. Groups even numbers before odd numbers.
     * @param a original integers
     * @return a new array preserving order within each group
     */
    public static int[] oddsLast(int[] a) {
        int[] result = new int[a.length];
        int index = 0;
        for (int x : a) {
            if (x % 2 == 0) {
                result[index++] = x;
            }
        }
        for (int x : a) {
            if (x % 2 != 0) {
                result[index++] = x;
            }
        }
        return result;
    }

    /**
     * 11. Removes positive and negative zeros.
     * @param a real numbers
     * @return a new array of nonzero values in input order
     */
    public static double[] removeZeros(double[] a) {
        int size = 0;
        for (double x : a) {
            if (x != 0) {
                size++;
            }
        }
        double[] result = new double[size];
        int index = 0;
        for (double x : a) {
            if (x != 0) {
                result[index++] = x;
            }
        }
        return result;
    }

    /**
     * 12. Finds the longest contiguous run allowing equal neighbors.
     * @param a sequence to inspect
     * @return the first longest nondecreasing run, or an empty array for empty input
     */
    public static int[] longestRun(int[] a) {
        int start = 0;
        int bestStart = 0;
        int bestLength = 0;
        for (int i = 0; i < a.length; i++) {
            if (i > 0 && a[i] < a[i - 1]) {
                start = i;
            }
            int length = i - start + 1;
            if (length > bestLength) {
                bestStart = start;
                bestLength = length;
            }
        }
        return Arrays.copyOfRange(a, bestStart, bestStart + bestLength);
    }

    /**
     * 13. Converts a binary digit array without a fixed integer size limit.
     * @param bits binary digits, most significant first
     * @return the represented nonnegative integer
     * @throws IllegalArgumentException for empty input or invalid digits
     */
    public static BigInteger toDecimal(int[] bits) {
        if (bits.length == 0) {
            throw new IllegalArgumentException("Missing binary digits");
        }
        BigInteger value = BigInteger.ZERO;
        for (int bit : bits) {
            if (bit != 0 && bit != 1) {
                throw new IllegalArgumentException("Invalid binary digit");
            }
            value = value.shiftLeft(1).add(BigInteger.valueOf(bit));
        }
        return value;
    }

    /**
     * 14. Prints all elements with column index greater than row index.
     * @param matrix rows to traverse in order
     */
    public static void printAboveDiagonal(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                System.out.println(matrix[i][j]);
            }
        }
    }

    /**
     * 15. Reflects a square matrix across its main diagonal in place.
     * @param matrix square matrix to modify
     * @throws IllegalArgumentException if the matrix is not square
     */
    public static void transpose(int[][] matrix) {
        for (int[] row : matrix) {
            if (row.length != matrix.length) {
                throw new IllegalArgumentException("Expected a square matrix");
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix.length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    /**
     * 16. Prints YES if every row has an even sum, otherwise prints NO.
     * @param matrix square or rectangular array of integers
     */
    public static void printEvenRows(int[][] matrix) {
        for (int[] row : matrix) {
            long sum = 0;
            for (int x : row) {
                sum += x;
            }
            if (sum % 2 != 0) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }
}
