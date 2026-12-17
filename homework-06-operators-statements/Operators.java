/** Java SE 8 operator exercises. */
public class Operators {

    /**
     * Runs the exercises in worksheet order.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        integerArithmetic();
        doubleArithmetic();
        precedence();
        unaryOperators();
        assignments();
        comparisons();
        correctedTypes();
        swapWithTemp();
        swapWithoutTemp();
        sumToOneHundred();
        bitwiseAndLogical();
        shifts();
        multiplyByShifting(5);
    }

    /** Prints the sum, product, integer quotient, difference and remainder of 8 and 6. */
    public static void integerArithmetic() {
        System.out.println("1. Integer arithmetic");
        int a = 8;
        int b = 6;
        System.out.println(a + b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a - b);
        System.out.println(a % b);
    }

    /** Prints the five arithmetic results for 6.4 and 0.03 without rounding. */
    public static void doubleArithmetic() {
        System.out.println("2. Double arithmetic");
        double c = 6.4;
        double d = 0.03;
        System.out.println(c + d);
        System.out.println(c * d);
        System.out.println(c / d);
        System.out.println(c - d);
        System.out.println(c % d);
    }

    /** Prints the results of the grouped and ungrouped expressions. */
    public static void precedence() {
        System.out.println("3. Precedence");
        int x = 2 * ((5 + 3) * 4 - 8);
        int y = 2 * 5 + 3 * 4 - 8;
        System.out.println(x);
        System.out.println(y);
    }

    /** Prints unary results in order and the final values of x and y. */
    public static void unaryOperators() {
        System.out.println("4. Unary operators");
        int e = 10;
        int f = -88;
        boolean n1 = true;
        System.out.println(-e);
        System.out.println(-f);
        System.out.println(+e);
        System.out.println(-e + 92);
        System.out.println(!n1);
        System.out.println(!(!n1));
        System.out.println(e++);
        System.out.println(--f);

        int x = 3;
        int y = ++x * 5 / x-- + --x;
        System.out.println("x is " + x);
        System.out.println("y is " + y);
    }

    /** Prints cast, overflow and assignment results using separate scopes for y. */
    public static void assignments() {
        System.out.println("5. Assignment");
        int x = (int) 1.0;
        System.out.println(x);
        {
            short y = (short) 1921222;
            System.out.println(y);
        }
        System.out.println(2147483647 + 1);
        {
            long y = (x = 3);
            System.out.println(y);
        }
        {
            boolean a = false;
            // The worksheet assigns true to y. Use the declared boolean a.
            boolean b = (a = true);
            System.out.println(x);
            System.out.println("a = " + a);
            System.out.println("b = " + b);
        }
    }

    /** Prints four ordered comparisons of 10 and 20. */
    public static void comparisons() {
        System.out.println("6. Relational operators");
        int x = 10;
        int y = 20;
        System.out.println(x < y);
        System.out.println(x <= y);
        System.out.println(x >= y);
        System.out.println(x > y);
    }

    /** Prints the corrected float, byte, short and int values for the given inputs. */
    public static void correctedTypes() {
        System.out.println("7. Type corrections");
        {
            float y = 2.1f;
            System.out.println(y);
        }
        {
            byte x = 5;
            byte y = 10;
            // Arithmetic promotes byte operands to int.
            byte z = (byte) (x + y);
            System.out.println(z);
        }
        {
            short x = 10;
            short y = 3;
            short z = (short) (x * y);
            System.out.println(z);
        }
        {
            long x = 10;
            int y = 5;
            // The product is long and 50 fits in int.
            y = (int) (y * x);
            System.out.println(y);
        }
    }

    /** Swaps 10 and 5 using a temporary variable and prints both results. */
    public static void swapWithTemp() {
        System.out.println("8. Swap with a temporary variable");
        int a = 10;
        int b = 5;
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a = " + a + ", b = " + b);
    }

    /** Swaps 10 and 5 using only addition and subtraction and prints both results. */
    public static void swapWithoutTemp() {
        System.out.println("9. Swap without a temporary variable");
        int a = 10;
        int b = 5;
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("a = " + a + ", b = " + b);
    }

    /** Prints the sum of the integers from 1 through 100 without a loop. */
    public static void sumToOneHundred() {
        System.out.println("10. Sum from 1 to 100");
        int n = 100;
        System.out.println(n * (n + 1) / 2);
    }

    /** Prints the eight expressions in order, preserving the increment of a. */
    public static void bitwiseAndLogical() {
        System.out.println("Bitwise and logical operators");
        int a = 8;
        int b = 3;
        System.out.println(a & b);
        System.out.println(a ^ b);
        System.out.println(a | b);
        System.out.println(~a);
        System.out.println(true || (a < 4));
        System.out.println((b >= 6) || (++a <= 7));
        System.out.println((a < b) ? a : b);
        System.out.println(b ^ b);
    }

    /** Prints the two left shifts and two signed right shifts in worksheet order. */
    public static void shifts() {
        System.out.println("Shift 1. Left and right shifts");
        System.out.println(10 << 2);
        System.out.println(-10 << 3);
        System.out.println(20 >> 2);
        System.out.println(15 >> 3);
    }

    /**
     * Prints the products by 8 and 16 using left shifts with normal int overflow.
     * @param number integer to shift
     */
    public static void multiplyByShifting(int number) {
        System.out.println("Shift 2. Products by 8 and 16");
        System.out.println(number << 3);
        System.out.println(number << 4);
    }
}
